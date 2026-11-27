(ns tg2email.mail
    (:require   [postal.core :as postal]

                [clojure.string :as str]))

(def MAILBOX
  "smtp.maildomain.ru:587 tg-email-bot@example.ru:pass"
    (let [raw 
          (slurp "mailbox")
          
          splat
          (str/split raw #" ")
          
          box
          (str/split (first splat) #":")
          
          user
          (str/split (second splat) #"@")
          
          user
          (flatten [(first user) (str/split (second user) #":")])
          
          parsed
          (flatten [box user])
          ]
    {:host (first box)
     :port (parse-long (second box))
     :user (format "%s@%s" (first user) (second user))
     :pass (nth user 2)
     :auth "plain"
     :domain (second user)
     :tls true}))


(defn send-email
    [{:keys [mailbox to]} subject body]
    (prn subject)
    (prn body)
    (postal/send-message mailbox
                    {   :from (:user mailbox)
                        :to to
                        :subject subject
                        :body    body}))