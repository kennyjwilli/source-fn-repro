**Steps to reproduce:**

1. Start a REPL from the root directory: `clj -A:lib1`

2. In the REPL, run these commands:
```clojure
Clojure 1.12.1
user=> (load-file "code/lib1/src/foo/b.clj")
#'foo.b/func-b

user=> (meta #'foo.b/func-b)
{:arglists ([]), :line 4, :column 1, :file "/Users/kenny/github/source-fn-repro/code/lib1/src/foo/b.clj", :name func-b, :ns #object[clojure.lang.Namespace 0x21325036 "foo.b"]}

user=> (meta #'foo.a/func-a)
{:arglists ([]), :line 2, :column 1, :file "foo/a.clj", :name func-a, :ns #object[clojure.lang.Namespace 0x6de30571 "foo.a"]}
```

**The issue:** Notice that `func-b` shows the full file path, but `func-a` only shows the relative path `"foo/a.clj"` without the complete directory structure.
