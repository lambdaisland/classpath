# Unreleased

## Added

## Fixed

- [watcher] Keep libraries that were added by an earlier reload, instead of
  dropping them on the next change event (regression in 0.10.77)
- [watcher] Also reload when `deps.edn` is saved by renaming a temporary file
  over it

## Changed

# 0.10.77 (2026-12-23 / b2a5f2a)

## Added

- Let `priority-class-loader` also update the `java.class.path` system property,
  some tooling (e.g. Compliment) relies on this being up to date

# 0.9.74 (2026-08-24 / 990ac03)

## Changed

- Bump tools.deps, replace deprecated call

# 0.8.70 (2026-07-04 / ea58636)

## Changed

- Bump rewrite-clj and lambdaisland/open-source tooling

# 0.7.66 (2026-06-23 / 5186682)

## Changed

- Upgrade dependencies
- Switch from tools.deps.alpha to tools.deps

# 0.6.58 (2024-12-04 / 3edd4ca)

## Fixed

- Fix handling of InnocuousThread (i.e. skip them, not much more we can do)

## Changed

- Upgraded dependencies

# 0.5.48 (2024-01-10 / 2228a54)

## Changed

- Upgraded dependencies

# 0.4.44 (2022-09-08 / 0c66dda)

## Added

- [watcher] Add a `:watch-paths` option, to watch additional files. Presumable
  in combination with a custom `:basis-fn`

# 0.3.40 (2022-09-08 / 73c9529)

## Added

- [watcher] Support for custom basis-fn
- [watcher] Check for aliases in `:extra` deps file

## Fixed

- [watcher] Fix watcher stop! function

# 0.2.37 (2022-08-26 / 34be62f)

## Changed

- Upgrade directory-watcher to the latest version
- Prefix output from watch-deps with `[watch-deps]`
- Print a message when the watcher triggers, but no classpath changes are made

# 0.1.33 (2022-08-25 / fd51db4)

- Fix typo in the README's example and one in doc-string

## Added

- Support watching multiple `deps.edn` files referenced via `:local/root`

## Fixed

## Changed

# 0.0.27 (2021-10-06 / 719c1f5)

## Fixed

- Watch-deps now triggers on Mac
- Support both `main` and `master` as branch names in `git-pull-lib`
- Speed up resource lookups in priority classloader
- Several extra convenience functions for working with classloaders

# 0.0.0

## First announced version (git only)

- Classpath inspection utilities
- Priority classloader for overrides
- deps watcher
- git-pull-lib
