#!/usr/bin/env bash
# Checks every reference solution against its tests (exercises and FRQs).
fail=0
check() {   # $1 = folder with tests, $2 = folder with solution files
  tmp=$(mktemp -d)
  cp -r "$1". "$tmp"/
  cp "$2"*.java "$tmp"/
  test=$(basename "$(ls "$tmp"/*Test.java)" .java)
  echo "== $1 =="
  if ! (cd "$tmp" && javac *.java && java "$test"); then
    fail=1
  fi
  rm -rf "$tmp"
}
for dir in exercises/*/*/; do check "$dir" "solutions/${dir#exercises/}"; done
for dir in frq/*/; do check "$dir" "solutions/$dir"; done
if [ $fail -ne 0 ]; then echo "SOME TESTS FAILED"; fi
exit $fail
