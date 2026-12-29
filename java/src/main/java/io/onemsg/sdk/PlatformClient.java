package io.onemsg.sdk;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/** Platform API client. Bearer API key, not the WhatsApp channel token. */
public class PlatformClient {
    private final String apiKey;
    private final String baseUrl;
    private final HttpClient http = HttpClient.newHttpClient();

    public PlatformClient(String apiKey, String baseUrl) {
        if (apiKey == null || apiKey.isBlank()) throw new IllegalArgumentException("apiKey is required");
        this.apiKey = apiKey.trim();
        this.baseUrl = (baseUrl == null || baseUrl.isBlank() ? "https://api.1msg.io" : baseUrl).replaceAll("/+$", "");
    }

    private String fill(String template, Map<String, String> path, String[] names) {
        String urlPath = template;
        for (String name : names) {
            if (path == null || !path.containsKey(name)) throw new IllegalArgumentException("missing path param " + name);
            urlPath = urlPath.replace("{" + name + "}", URLEncoder.encode(path.get(name), StandardCharsets.UTF_8));
        }
        return urlPath;
    }

    private String request(String method, String urlPath, String query, String body, String upload, boolean text) throws Exception {
        String endpoint = baseUrl + urlPath + (query == null || query.isBlank() ? "" : "?" + query);
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(endpoint))
            .header("Authorization", "Bearer " + apiKey)
            .header("Accept", text ? "*/*" : "application/json");
        if (body != null && !upload.isEmpty()) {
            String boundary = "1msg-platform-upload";
            String form = "--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + upload + "\"; filename=\"" + upload + ".csv\"\r\nContent-Type: text/csv\r\n\r\n" + body + "\r\n--" + boundary + "--\r\n";
            request.header("Content-Type", "multipart/form-data; boundary=" + boundary).method(method, HttpRequest.BodyPublishers.ofString(form));
        } else if (body != null) {
            request.header("Content-Type", "application/json").method(method, HttpRequest.BodyPublishers.ofString(body));
        } else {
            request.method(method, HttpRequest.BodyPublishers.noBody());
        }
        HttpResponse<String> response = http.send(request.build(), HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new PlatformError(response.statusCode(), response.body());
        }
        return response.body();
    }

    public String listInboxChannels(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/channels", path, new String[]{}), query, body, "", false);
    }

    public String listInboxChannelAssignees(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/channels/{channelId}/assignees", path, new String[]{"channelId"}), query, body, "", false);
    }

    public String listInboxConversations(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/conversations", path, new String[]{}), query, body, "", false);
    }

    public String searchInboxConversations(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/conversations/search", path, new String[]{}), query, body, "", false);
    }

    public String countInboxConversations(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/conversations/counts", path, new String[]{}), query, body, "", false);
    }

    public String getInboxConversation(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/conversations/{conversationId}", path, new String[]{"conversationId"}), query, body, "", false);
    }

    public String updateInboxConversationStatus(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/inbox/conversations/{conversationId}/status", path, new String[]{"conversationId"}), query, body, "", false);
    }

    public String updateInboxConversationAssignee(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/inbox/conversations/{conversationId}/assignee", path, new String[]{"conversationId"}), query, body, "", false);
    }

    public String listInboxConversationMessages(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/conversations/{conversationId}/messages", path, new String[]{"conversationId"}), query, body, "", false);
    }

    public String blockInboxContact(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/inbox/conversations/{conversationId}/block", path, new String[]{"conversationId"}), query, body, "", false);
    }

    public String unblockInboxContact(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/inbox/conversations/{conversationId}/unblock", path, new String[]{"conversationId"}), query, body, "", false);
    }

    public String renameInboxConversation(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/inbox/conversations/{conversationId}/title", path, new String[]{"conversationId"}), query, body, "", false);
    }

    public String listInboxContacts(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/contacts", path, new String[]{}), query, body, "", false);
    }

    public String getInboxWebhook(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/inbox/webhook", path, new String[]{}), query, body, "", false);
    }

    public String setInboxWebhook(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PUT", fill("/api/v1/inbox/webhook", path, new String[]{}), query, body, "", false);
    }

    public String deleteInboxWebhook(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("DELETE", fill("/api/v1/inbox/webhook", path, new String[]{}), query, body, "", false);
    }

    public String rotateInboxWebhookSecret(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/inbox/webhook/secret", path, new String[]{}), query, body, "", false);
    }

    public String listCampaignSegments(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/segments", path, new String[]{}), query, body, "", false);
    }

    public String createCampaignSegment(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/segments", path, new String[]{}), query, body, "", false);
    }

    public String getCampaignSegment(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/segments/{segmentId}", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String updateCampaignSegment(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/campaigns/segments/{segmentId}", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String deleteCampaignSegment(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("DELETE", fill("/api/v1/campaigns/segments/{segmentId}", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String listCampaignSegmentMembers(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/segments/{segmentId}/members", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String addCampaignSegmentMembers(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/segments/{segmentId}/members", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String replaceCampaignSegmentMembers(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PUT", fill("/api/v1/campaigns/segments/{segmentId}/members", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String removeCampaignSegmentMembers(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("DELETE", fill("/api/v1/campaigns/segments/{segmentId}/members", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String updateCampaignSegmentMember(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/campaigns/segments/{segmentId}/members/{memberId}", path, new String[]{"segmentId", "memberId"}), query, body, "", false);
    }

    public String listCampaigns(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns", path, new String[]{}), query, body, "", false);
    }

    public String createCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns", path, new String[]{}), query, body, "", false);
    }

    public String getCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String updateCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/campaigns/{campaignId}", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String previewCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}/preview", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String sendCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/send", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String scheduleCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/campaigns/{campaignId}/schedule", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String unscheduleCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/unschedule", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String pauseCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/pause", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String resumeCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/resume", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String completeCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/complete", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String testCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/test", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String getCampaignAnalytics(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}/analytics", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String listCampaignAnalyticsRecipients(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}/analytics/recipients", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String listCampaignAnalyticsReplies(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}/analytics/replies", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String listCampaignAnalyticsErrors(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}/analytics/errors", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String previewCampaignSegment(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/segments/preview", path, new String[]{}), query, body, "", false);
    }

    public String materializeCampaignSegment(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/segments/{segmentId}/materialize", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String importCampaignSegmentFromRules(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/segments/{segmentId}/import-from-rules", path, new String[]{"segmentId"}), query, body, "", false);
    }

    public String downloadCampaignSegmentMembersTemplate(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/segments/members/template", path, new String[]{}), query, body, "", true);
    }

    public String exportCampaignSegmentMembers(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/segments/{segmentId}/members/export", path, new String[]{"segmentId"}), query, body, "", true);
    }

    public String importCampaignSegmentMembers(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/segments/{segmentId}/members/import", path, new String[]{"segmentId"}), query, body, "file", false);
    }

    public String listCampaignStoplist(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/stoplist", path, new String[]{}), query, body, "", false);
    }

    public String addCampaignStoplistEntry(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/stoplist", path, new String[]{}), query, body, "", false);
    }

    public String removeCampaignStoplistEntry(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("DELETE", fill("/api/v1/campaigns/stoplist", path, new String[]{}), query, body, "", false);
    }

    public String listCampaignStoplistKeywords(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/stoplist/keywords", path, new String[]{}), query, body, "", false);
    }

    public String addCampaignStoplistKeyword(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/stoplist/keywords", path, new String[]{}), query, body, "", false);
    }

    public String deleteCampaignStoplistKeyword(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("DELETE", fill("/api/v1/campaigns/stoplist/keywords/{keywordId}", path, new String[]{"keywordId"}), query, body, "", false);
    }

    public String getCampaignStoplistSettings(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/stoplist/settings", path, new String[]{}), query, body, "", false);
    }

    public String updateCampaignStoplistSettings(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("PATCH", fill("/api/v1/campaigns/stoplist/settings", path, new String[]{}), query, body, "", false);
    }

    public String downloadCampaignCostExpenses(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/cost/expenses.csv", path, new String[]{}), query, body, "", true);
    }

    public String listCampaignCostExpenses(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/cost/expenses", path, new String[]{}), query, body, "", false);
    }

    public String forecastCampaignCost(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}/cost/forecast", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String getCampaignCostActual(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("GET", fill("/api/v1/campaigns/{campaignId}/cost/actual", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String retryFailedCampaign(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/retry-failed", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public String validateCampaignVariables(java.util.Map<String, String> path, String query, String body) throws Exception {
        return request("POST", fill("/api/v1/campaigns/{campaignId}/validate-variables", path, new String[]{"campaignId"}), query, body, "", false);
    }

    public static class PlatformError extends Exception {
        public final int status;
        public final String body;
        public PlatformError(int status, String body) {
            super("Platform API HTTP " + status);
            this.status = status;
            this.body = body;
        }
    }
}
