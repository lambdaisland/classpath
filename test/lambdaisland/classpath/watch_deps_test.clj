(ns lambdaisland.classpath.watch-deps-test
  (:require [clojure.java.io :as io]
            [clojure.test :refer [deftest is testing]]
            [lambdaisland.classpath :as licp]
            [lambdaisland.classpath.watch-deps :as watch-deps])
  (:import (java.nio.file Files)
           (java.nio.file.attribute FileAttribute)))

(defn temp-dir []
  (str (Files/createTempDirectory "watch-deps-test" (into-array FileAttribute []))))

(defn wait-for [pred]
  (loop [n 100]
    (cond (pred) true
          (zero? n) false
          :else (do (Thread/sleep 50) (recur (dec n))))))

(deftest on-event-test
  (testing "every event keeps the libraries that an earlier event added"
    (let [class-path (System/getProperty "java.class.path")
          lib-dir    (temp-dir)
          resource   (str "watch-deps-test-" (random-uuid) ".txt")
          deps-path  (watch-deps/path watch-deps/process-root-path "deps.edn")
          event!     #(with-out-str
                        (#'watch-deps/on-event
                         [deps-path]
                         {:basis-fn (constantly {:classpath-roots [lib-dir]})}
                         {:type % :path deps-path}))
          ;; the loader is installed asynchronously, so look for a new one
          loader     #(.getContextClassLoader (Thread/currentThread))]
      (spit (io/file lib-dir resource) "")
      (try
        (doseq [type [:modify :modify :create]]
          (let [before (loader)]
            (event! type)
            (is (wait-for #(not= before (loader))))
            (is (some? (io/resource resource)))))
        (finally
          (System/setProperty "java.class.path" class-path)
          (licp/install-priority-loader! []))))))
