(ns foo.b
  (:require [foo.a :as a]))

(defn func-b [] (str "from b, calling: " (a/func-a)))
