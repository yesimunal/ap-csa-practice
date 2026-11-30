#!/usr/bin/env bash
# Checks every reference solution against its exercise's tests.
fail=0
for dir in exercises/*/*/; do
  rel=${dir#exercises/}
  tmp=$(mktemp -d)
  cp -r "$dir". "$tmp"/
  cp "solutions/$rel"*.java "$tmp"/
  test=$(basename "$(ls "$tmp"/*Test.java)" .java)
  echo "== $rel =="
  if ! (cd "$tmp" && javac *.java && java "$test"); then
    fail=1
  fi
  rm -rf "$tmp"
done
if [ $fail -ne 0 ]; then echo "SOME TESTS FAILED"; fi
exit $fail
