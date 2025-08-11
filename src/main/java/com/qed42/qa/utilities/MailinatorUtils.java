package com.qed42.qa.utilities;

import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
/*
public class MailinatorUtils {

    public static String getSetPasswordLink(String inboxName) {
        String token = "32267ef66f8f454bb869d5e1d683dfc0";
        //https://api.mailinator.com/api/v2/domains/private/inboxes/test2?token=32267ef66f8f454bb869d5e1d683dfc0
        String inboxUrl = "https://api.mailinator.com/api/v2/domains/private/inboxes/" + inboxName + "?token=" + token;

        try {
            // Step 1: Fetch inbox
            HttpResponse<String> inboxResponse = Unirest.get(inboxUrl).asString();
            JSONObject inboxJson = new JSONObject(inboxResponse.getBody());
            JSONArray msgs = inboxJson.getJSONArray("msgs");

            for (int i = 0; i < msgs.length(); i++) {
                JSONObject msg = msgs.getJSONObject(i);
                if (msg.getString("subject").toLowerCase().contains("set password")) {
                    String messageId = msg.getString("id");

                    // Step 2: Fetch message body
                    String messageUrl = "https://api.mailinator.com/api/v2/domains/private/messages/" + messageId + "?token=" + token;
                    HttpResponse<String> messageResponse = Unirest.get(messageUrl).asString();
                    JSONObject messageJson = new JSONObject(messageResponse.getBody());
                    JSONArray parts = messageJson.getJSONObject("data").getJSONArray("parts");
                    String body = parts.getJSONObject(0).getString("body");

                    // Step 3: Extract link
                    Pattern pattern = Pattern.compile("http://d8test\\.illinoislegalaid\\.org/user/reset/[^\"]+");
                    Matcher matcher = pattern.matcher(body);
                    if (matcher.find()) {
                        String resetLink = matcher.group();
                        System.out.println("✅ Set Password Link Found: " + resetLink);
                        return resetLink;
                    } else {
                        throw new RuntimeException("❌ Set password link not found in email body.");
                    }
                }
            }

            throw new RuntimeException("❌ 'Set password' email not found in inbox: " + inboxName);

        } catch (Exception e) {
            throw new RuntimeException("⚠️ Error fetching email: " + e.getMessage(), e);
        }
    }
   
}

*/

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.apache.http.client.fluent.Request;

public class MailinatorUtils {

    private static final String API_TOKEN = "32267ef66f8f454bb869d5e1d683dfc0";
    private static final String BASE_URL = "https://api.mailinator.com/api/v2/domains/private/inboxes/";

    public static String getSetPasswordLink(String inboxName) {
        try {
            // Step 1: Get messages in inbox
            String inboxUrl = BASE_URL + inboxName + "?token=" + API_TOKEN;
            String inboxResponse = Request.Get(inboxUrl)
                    .connectTimeout(10000)
                    .socketTimeout(10000)
                    .execute()
                    .returnContent()
                    .asString();

            JSONObject inboxJson = new JSONObject(new JSONTokener(inboxResponse));
            JSONArray messages = inboxJson.getJSONArray("msgs");

            if (messages.length() == 0) {
                throw new RuntimeException("⚠️ No emails found in inbox: " + inboxName);
            }

            // Get the ID of the most recent message
            String messageId = messages.getJSONObject(0).getString("id");
            
            System.out.println("Test >>>>>>>>>" + messageId);
            
            // Step 2: Fetch full message content
            String msgUrl = "https://api.mailinator.com/api/v2/domains/private/messages/" + messageId + "?token=" + API_TOKEN;
            String msgResponse = Request.Get(msgUrl)
                    .connectTimeout(10000)
                    .socketTimeout(10000)
                    .execute()
                    .returnContent()
                    .asString();

            JSONObject msgJson = new JSONObject(new JSONTokener(msgResponse));
            JSONArray parts = msgJson.getJSONArray("parts");
            String body = parts.getJSONObject(0).getString("body");

            // Step 3: Extract reset link
            String[] lines = body.split("\\r?\\n");
            for (String line : lines) {
                if (line.startsWith("http://d8test.illinoislegalaid.org/user/reset")) {
                    return line.trim();
                }
            }

            throw new RuntimeException("❌ Reset link not found in email body.");

        } catch (Exception e) {
            throw new RuntimeException("⚠️ Error fetching email: " + e.getMessage(), e);
        }
    }
    
 //   private static final String BASE_URL = "https://api.mailinator.com/api/v2/domains/private/inboxes/";
    private static final String MESSAGE_URL = "https://api.mailinator.com/api/v2/domains/private/messages/";

    public static String getSetPasswordLink1(String inboxName) {
        try {
            // Step 1: Fetch inbox messages
            String inboxUrl = BASE_URL + inboxName + "?token=" + API_TOKEN;
            String inboxResponse = Request.Get(inboxUrl)
                    .connectTimeout(10000)
                    .socketTimeout(10000)
                    .execute()
                    .returnContent()
                    .asString();

            JSONObject inboxJson = new JSONObject(new JSONTokener(inboxResponse));
            JSONArray messages = inboxJson.getJSONArray("msgs");

            if (messages.length() == 0) {
                throw new RuntimeException("⚠️ No emails found in inbox: " + inboxName);
            }

            // Step 2: Loop through messages to find reset link
            for (int i = 0; i < messages.length(); i++) {
                JSONObject msg = messages.getJSONObject(i);
                String subject = msg.optString("subject", "").toLowerCase();
                String messageId = msg.getString("id");

                System.out.println("📧 Checking email subject: " + subject);

                // Step 3: Fetch full message content
                String messageUrl = MESSAGE_URL + messageId + "?token=" + API_TOKEN;
                String msgResponse = Request.Get(messageUrl)
                        .connectTimeout(10000)
                        .socketTimeout(10000)
                        .execute()
                        .returnContent()
                        .asString();

                JSONObject msgJson = new JSONObject(new JSONTokener(msgResponse));
                JSONArray parts = msgJson.getJSONObject("data").getJSONArray("parts");
                String body = parts.getJSONObject(0).getString("body");

                // Step 4: Extract reset password link using regex
                Pattern pattern = Pattern.compile("https?://d8test\\.illinoislegalaid\\.org/user/reset/[^\"><\\s]+");
                Matcher matcher = pattern.matcher(body);

                if (matcher.find()) {
                    String resetLink = matcher.group().trim();
                    System.out.println("✅ Found reset link: " + resetLink);
                    return resetLink;
                }
            }

            throw new RuntimeException("❌ No matching email with password link found in inbox: " + inboxName);

        } catch (Exception e) {
            throw new RuntimeException("⚠️ Error fetching email: " + e.getMessage(), e);
        }
    }
    
   //  public static String getSetPasswordLinkUniversal(String inboxName) {
       public static String getSetPasswordLinkUniversal(String inboxName) {
        try {
            String inboxUrl = BASE_URL + inboxName + "?token=" + API_TOKEN;
            String inboxResponse = Request.Get(inboxUrl)
                    .connectTimeout(10000)
                    .socketTimeout(10000)
                    .execute()
                    .returnContent()
                    .asString();

            JSONObject inboxJson = new JSONObject(new JSONTokener(inboxResponse));
            JSONArray messages = inboxJson.optJSONArray("msgs");

            if (messages == null || messages.length() == 0) {
                throw new RuntimeException("⚠️ No emails found in inbox: " + inboxName);
            }

            for (int i = 0; i < messages.length(); i++) {
                JSONObject msg = messages.getJSONObject(i);
                String subject = msg.optString("subject", "").toLowerCase();
                String messageId = msg.optString("id");

                if (messageId.isEmpty()) continue;

                System.out.println("📨 Checking message: " + subject);

                String messageUrl = MESSAGE_URL + messageId + "?token=" + API_TOKEN;
                String msgResponse = Request.Get(messageUrl)
                        .connectTimeout(10000)
                        .socketTimeout(10000)
                        .execute()
                        .returnContent()
                        .asString();

                JSONObject msgJson = new JSONObject(new JSONTokener(msgResponse));
                JSONArray parts;

                // Fallback: some responses wrap parts inside "data", others do not
                if (msgJson.has("data")) {
                    parts = msgJson.getJSONObject("data").getJSONArray("parts");
                } else if (msgJson.has("parts")) {
                    parts = msgJson.getJSONArray("parts");
                } else {
                    continue;
                }

                for (int j = 0; j < parts.length(); j++) {
                    String body = parts.getJSONObject(j).optString("body", "");

                    // Adjusted regex: accepts dev/stage/prod
                    Pattern pattern = Pattern.compile("https?://(d8test|stage|www)\\.illinoislegalaid\\.org/user/reset/[^\"><\\s]+");
                    Matcher matcher = pattern.matcher(body);

                    if (matcher.find()) {
                        String resetLink = matcher.group().trim();
                        System.out.println("✅ Found reset link: " + resetLink);
                        return resetLink;
                    }
                }
            }

            throw new RuntimeException("❌ No reset link found in inbox: " + inboxName);

        } catch (Exception e) {
            throw new RuntimeException("⚠️ Error fetching email: " + e.getMessage(), e);
        }
    }

}
