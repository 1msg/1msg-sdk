using System; using System.Collections.Generic; using System.Net.Http; using System.Text; using System.Threading.Tasks; using Newtonsoft.Json;

namespace OneMsg.Sdk
{
    public class PlatformError : Exception
    {
        public int Status { get; }
        public string ResponseBody { get; }
        public PlatformError(int status, string responseBody) : base("Platform API HTTP " + status)
        {
            Status = status;
            ResponseBody = responseBody;
        }
    }

    /// <summary>Platform API client. Bearer API key, not the WhatsApp channel token.</summary>
    public class PlatformClient
    {
        private readonly HttpClient http = new HttpClient();
        public string ApiKey { get; }
        public string BaseUrl { get; }

        public PlatformClient(string apiKey, string baseUrl = "https://api.1msg.io")
        {
            if (string.IsNullOrWhiteSpace(apiKey)) throw new ArgumentException("apiKey is required");
            ApiKey = apiKey.Trim();
            BaseUrl = (string.IsNullOrWhiteSpace(baseUrl) ? "https://api.1msg.io" : baseUrl).TrimEnd('/');
        }

        public async Task<string> CallAsync(string operationId, IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null)
        {
            Op spec;
            if (!Operations.TryGetValue(operationId, out spec)) throw new ArgumentException("unknown platform operation " + operationId);
            var urlPath = spec.Path;
            foreach (var name in spec.PathParams)
            {
                string value;
                if (path == null || !path.TryGetValue(name, out value)) throw new ArgumentException("missing path param " + name);
                urlPath = urlPath.Replace("{" + name + "}", Uri.EscapeDataString(value));
            }
            var endpoint = BaseUrl + urlPath;
            if (query != null && query.Count > 0)
            {
                var pairs = new List<string>();
                foreach (var entry in query) pairs.Add(Uri.EscapeDataString(entry.Key) + "=" + Uri.EscapeDataString(entry.Value));
                endpoint += "?" + string.Join("&", pairs);
            }
            var request = new HttpRequestMessage(new HttpMethod(spec.Method), endpoint);
            request.Headers.TryAddWithoutValidation("Authorization", "Bearer " + ApiKey);
            request.Headers.TryAddWithoutValidation("Accept", spec.Text ? "*/*" : "application/json");
            if (body != null && spec.Upload.Length > 0)
            {
                var form = new MultipartFormDataContent();
                var part = new StringContent(body as string ?? JsonConvert.SerializeObject(body), Encoding.UTF8, "text/csv");
                form.Add(part, spec.Upload, spec.Upload + ".csv");
                request.Content = form;
            }
            else if (body != null) request.Content = new StringContent(JsonConvert.SerializeObject(body), Encoding.UTF8, "application/json");
            var response = await http.SendAsync(request);
            var text = await response.Content.ReadAsStringAsync();
            if (!response.IsSuccessStatusCode) throw new PlatformError((int)response.StatusCode, text);
            return text;
        }

        public Task<string> listInboxChannelsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listInboxChannels", path, query, body); }
        public Task<string> listInboxChannelAssigneesAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listInboxChannelAssignees", path, query, body); }
        public Task<string> listInboxConversationsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listInboxConversations", path, query, body); }
        public Task<string> searchInboxConversationsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("searchInboxConversations", path, query, body); }
        public Task<string> countInboxConversationsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("countInboxConversations", path, query, body); }
        public Task<string> getInboxConversationAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("getInboxConversation", path, query, body); }
        public Task<string> updateInboxConversationStatusAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("updateInboxConversationStatus", path, query, body); }
        public Task<string> updateInboxConversationAssigneeAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("updateInboxConversationAssignee", path, query, body); }
        public Task<string> listInboxConversationMessagesAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listInboxConversationMessages", path, query, body); }
        public Task<string> blockInboxContactAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("blockInboxContact", path, query, body); }
        public Task<string> unblockInboxContactAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("unblockInboxContact", path, query, body); }
        public Task<string> renameInboxConversationAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("renameInboxConversation", path, query, body); }
        public Task<string> listInboxContactsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listInboxContacts", path, query, body); }
        public Task<string> getInboxWebhookAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("getInboxWebhook", path, query, body); }
        public Task<string> setInboxWebhookAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("setInboxWebhook", path, query, body); }
        public Task<string> deleteInboxWebhookAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("deleteInboxWebhook", path, query, body); }
        public Task<string> rotateInboxWebhookSecretAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("rotateInboxWebhookSecret", path, query, body); }
        public Task<string> listCampaignSegmentsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignSegments", path, query, body); }
        public Task<string> createCampaignSegmentAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("createCampaignSegment", path, query, body); }
        public Task<string> getCampaignSegmentAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("getCampaignSegment", path, query, body); }
        public Task<string> updateCampaignSegmentAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("updateCampaignSegment", path, query, body); }
        public Task<string> deleteCampaignSegmentAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("deleteCampaignSegment", path, query, body); }
        public Task<string> listCampaignSegmentMembersAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignSegmentMembers", path, query, body); }
        public Task<string> addCampaignSegmentMembersAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("addCampaignSegmentMembers", path, query, body); }
        public Task<string> replaceCampaignSegmentMembersAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("replaceCampaignSegmentMembers", path, query, body); }
        public Task<string> removeCampaignSegmentMembersAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("removeCampaignSegmentMembers", path, query, body); }
        public Task<string> updateCampaignSegmentMemberAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("updateCampaignSegmentMember", path, query, body); }
        public Task<string> listCampaignsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaigns", path, query, body); }
        public Task<string> createCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("createCampaign", path, query, body); }
        public Task<string> getCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("getCampaign", path, query, body); }
        public Task<string> updateCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("updateCampaign", path, query, body); }
        public Task<string> previewCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("previewCampaign", path, query, body); }
        public Task<string> sendCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("sendCampaign", path, query, body); }
        public Task<string> scheduleCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("scheduleCampaign", path, query, body); }
        public Task<string> unscheduleCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("unscheduleCampaign", path, query, body); }
        public Task<string> pauseCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("pauseCampaign", path, query, body); }
        public Task<string> resumeCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("resumeCampaign", path, query, body); }
        public Task<string> completeCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("completeCampaign", path, query, body); }
        public Task<string> testCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("testCampaign", path, query, body); }
        public Task<string> getCampaignAnalyticsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("getCampaignAnalytics", path, query, body); }
        public Task<string> listCampaignAnalyticsRecipientsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignAnalyticsRecipients", path, query, body); }
        public Task<string> listCampaignAnalyticsRepliesAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignAnalyticsReplies", path, query, body); }
        public Task<string> listCampaignAnalyticsErrorsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignAnalyticsErrors", path, query, body); }
        public Task<string> previewCampaignSegmentAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("previewCampaignSegment", path, query, body); }
        public Task<string> materializeCampaignSegmentAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("materializeCampaignSegment", path, query, body); }
        public Task<string> importCampaignSegmentFromRulesAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("importCampaignSegmentFromRules", path, query, body); }
        public Task<string> downloadCampaignSegmentMembersTemplateAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("downloadCampaignSegmentMembersTemplate", path, query, body); }
        public Task<string> exportCampaignSegmentMembersAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("exportCampaignSegmentMembers", path, query, body); }
        public Task<string> importCampaignSegmentMembersAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("importCampaignSegmentMembers", path, query, body); }
        public Task<string> listCampaignStoplistAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignStoplist", path, query, body); }
        public Task<string> addCampaignStoplistEntryAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("addCampaignStoplistEntry", path, query, body); }
        public Task<string> removeCampaignStoplistEntryAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("removeCampaignStoplistEntry", path, query, body); }
        public Task<string> listCampaignStoplistKeywordsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignStoplistKeywords", path, query, body); }
        public Task<string> addCampaignStoplistKeywordAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("addCampaignStoplistKeyword", path, query, body); }
        public Task<string> deleteCampaignStoplistKeywordAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("deleteCampaignStoplistKeyword", path, query, body); }
        public Task<string> getCampaignStoplistSettingsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("getCampaignStoplistSettings", path, query, body); }
        public Task<string> updateCampaignStoplistSettingsAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("updateCampaignStoplistSettings", path, query, body); }
        public Task<string> downloadCampaignCostExpensesAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("downloadCampaignCostExpenses", path, query, body); }
        public Task<string> listCampaignCostExpensesAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("listCampaignCostExpenses", path, query, body); }
        public Task<string> forecastCampaignCostAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("forecastCampaignCost", path, query, body); }
        public Task<string> getCampaignCostActualAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("getCampaignCostActual", path, query, body); }
        public Task<string> retryFailedCampaignAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("retryFailedCampaign", path, query, body); }
        public Task<string> validateCampaignVariablesAsync(IDictionary<string, string> path = null, IDictionary<string, string> query = null, object body = null) { return CallAsync("validateCampaignVariables", path, query, body); }

        private class Op
        {
            public Op(string method, string path, string[] pathParams, string upload, bool text) { Method = method; Path = path; PathParams = pathParams; Upload = upload; Text = text; }
            public string Upload { get; }
            public bool Text { get; }
            public string Method { get; }
            public string Path { get; }
            public string[] PathParams { get; }
        }

        private static readonly Dictionary<string, Op> Operations = new Dictionary<string, Op>
        {
            { "listInboxChannels", new Op("GET", "/api/v1/inbox/channels", new string[] {  }, "", false) },
            { "listInboxChannelAssignees", new Op("GET", "/api/v1/inbox/channels/{channelId}/assignees", new string[] { "channelId" }, "", false) },
            { "listInboxConversations", new Op("GET", "/api/v1/inbox/conversations", new string[] {  }, "", false) },
            { "searchInboxConversations", new Op("GET", "/api/v1/inbox/conversations/search", new string[] {  }, "", false) },
            { "countInboxConversations", new Op("GET", "/api/v1/inbox/conversations/counts", new string[] {  }, "", false) },
            { "getInboxConversation", new Op("GET", "/api/v1/inbox/conversations/{conversationId}", new string[] { "conversationId" }, "", false) },
            { "updateInboxConversationStatus", new Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/status", new string[] { "conversationId" }, "", false) },
            { "updateInboxConversationAssignee", new Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/assignee", new string[] { "conversationId" }, "", false) },
            { "listInboxConversationMessages", new Op("GET", "/api/v1/inbox/conversations/{conversationId}/messages", new string[] { "conversationId" }, "", false) },
            { "blockInboxContact", new Op("POST", "/api/v1/inbox/conversations/{conversationId}/block", new string[] { "conversationId" }, "", false) },
            { "unblockInboxContact", new Op("POST", "/api/v1/inbox/conversations/{conversationId}/unblock", new string[] { "conversationId" }, "", false) },
            { "renameInboxConversation", new Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/title", new string[] { "conversationId" }, "", false) },
            { "listInboxContacts", new Op("GET", "/api/v1/inbox/contacts", new string[] {  }, "", false) },
            { "getInboxWebhook", new Op("GET", "/api/v1/inbox/webhook", new string[] {  }, "", false) },
            { "setInboxWebhook", new Op("PUT", "/api/v1/inbox/webhook", new string[] {  }, "", false) },
            { "deleteInboxWebhook", new Op("DELETE", "/api/v1/inbox/webhook", new string[] {  }, "", false) },
            { "rotateInboxWebhookSecret", new Op("POST", "/api/v1/inbox/webhook/secret", new string[] {  }, "", false) },
            { "listCampaignSegments", new Op("GET", "/api/v1/campaigns/segments", new string[] {  }, "", false) },
            { "createCampaignSegment", new Op("POST", "/api/v1/campaigns/segments", new string[] {  }, "", false) },
            { "getCampaignSegment", new Op("GET", "/api/v1/campaigns/segments/{segmentId}", new string[] { "segmentId" }, "", false) },
            { "updateCampaignSegment", new Op("PATCH", "/api/v1/campaigns/segments/{segmentId}", new string[] { "segmentId" }, "", false) },
            { "deleteCampaignSegment", new Op("DELETE", "/api/v1/campaigns/segments/{segmentId}", new string[] { "segmentId" }, "", false) },
            { "listCampaignSegmentMembers", new Op("GET", "/api/v1/campaigns/segments/{segmentId}/members", new string[] { "segmentId" }, "", false) },
            { "addCampaignSegmentMembers", new Op("POST", "/api/v1/campaigns/segments/{segmentId}/members", new string[] { "segmentId" }, "", false) },
            { "replaceCampaignSegmentMembers", new Op("PUT", "/api/v1/campaigns/segments/{segmentId}/members", new string[] { "segmentId" }, "", false) },
            { "removeCampaignSegmentMembers", new Op("DELETE", "/api/v1/campaigns/segments/{segmentId}/members", new string[] { "segmentId" }, "", false) },
            { "updateCampaignSegmentMember", new Op("PATCH", "/api/v1/campaigns/segments/{segmentId}/members/{memberId}", new string[] { "segmentId", "memberId" }, "", false) },
            { "listCampaigns", new Op("GET", "/api/v1/campaigns", new string[] {  }, "", false) },
            { "createCampaign", new Op("POST", "/api/v1/campaigns", new string[] {  }, "", false) },
            { "getCampaign", new Op("GET", "/api/v1/campaigns/{campaignId}", new string[] { "campaignId" }, "", false) },
            { "updateCampaign", new Op("PATCH", "/api/v1/campaigns/{campaignId}", new string[] { "campaignId" }, "", false) },
            { "previewCampaign", new Op("GET", "/api/v1/campaigns/{campaignId}/preview", new string[] { "campaignId" }, "", false) },
            { "sendCampaign", new Op("POST", "/api/v1/campaigns/{campaignId}/send", new string[] { "campaignId" }, "", false) },
            { "scheduleCampaign", new Op("PATCH", "/api/v1/campaigns/{campaignId}/schedule", new string[] { "campaignId" }, "", false) },
            { "unscheduleCampaign", new Op("POST", "/api/v1/campaigns/{campaignId}/unschedule", new string[] { "campaignId" }, "", false) },
            { "pauseCampaign", new Op("POST", "/api/v1/campaigns/{campaignId}/pause", new string[] { "campaignId" }, "", false) },
            { "resumeCampaign", new Op("POST", "/api/v1/campaigns/{campaignId}/resume", new string[] { "campaignId" }, "", false) },
            { "completeCampaign", new Op("POST", "/api/v1/campaigns/{campaignId}/complete", new string[] { "campaignId" }, "", false) },
            { "testCampaign", new Op("POST", "/api/v1/campaigns/{campaignId}/test", new string[] { "campaignId" }, "", false) },
            { "getCampaignAnalytics", new Op("GET", "/api/v1/campaigns/{campaignId}/analytics", new string[] { "campaignId" }, "", false) },
            { "listCampaignAnalyticsRecipients", new Op("GET", "/api/v1/campaigns/{campaignId}/analytics/recipients", new string[] { "campaignId" }, "", false) },
            { "listCampaignAnalyticsReplies", new Op("GET", "/api/v1/campaigns/{campaignId}/analytics/replies", new string[] { "campaignId" }, "", false) },
            { "listCampaignAnalyticsErrors", new Op("GET", "/api/v1/campaigns/{campaignId}/analytics/errors", new string[] { "campaignId" }, "", false) },
            { "previewCampaignSegment", new Op("POST", "/api/v1/campaigns/segments/preview", new string[] {  }, "", false) },
            { "materializeCampaignSegment", new Op("POST", "/api/v1/campaigns/segments/{segmentId}/materialize", new string[] { "segmentId" }, "", false) },
            { "importCampaignSegmentFromRules", new Op("POST", "/api/v1/campaigns/segments/{segmentId}/import-from-rules", new string[] { "segmentId" }, "", false) },
            { "downloadCampaignSegmentMembersTemplate", new Op("GET", "/api/v1/campaigns/segments/members/template", new string[] {  }, "", true) },
            { "exportCampaignSegmentMembers", new Op("GET", "/api/v1/campaigns/segments/{segmentId}/members/export", new string[] { "segmentId" }, "", true) },
            { "importCampaignSegmentMembers", new Op("POST", "/api/v1/campaigns/segments/{segmentId}/members/import", new string[] { "segmentId" }, "file", false) },
            { "listCampaignStoplist", new Op("GET", "/api/v1/campaigns/stoplist", new string[] {  }, "", false) },
            { "addCampaignStoplistEntry", new Op("POST", "/api/v1/campaigns/stoplist", new string[] {  }, "", false) },
            { "removeCampaignStoplistEntry", new Op("DELETE", "/api/v1/campaigns/stoplist", new string[] {  }, "", false) },
            { "listCampaignStoplistKeywords", new Op("GET", "/api/v1/campaigns/stoplist/keywords", new string[] {  }, "", false) },
            { "addCampaignStoplistKeyword", new Op("POST", "/api/v1/campaigns/stoplist/keywords", new string[] {  }, "", false) },
            { "deleteCampaignStoplistKeyword", new Op("DELETE", "/api/v1/campaigns/stoplist/keywords/{keywordId}", new string[] { "keywordId" }, "", false) },
            { "getCampaignStoplistSettings", new Op("GET", "/api/v1/campaigns/stoplist/settings", new string[] {  }, "", false) },
            { "updateCampaignStoplistSettings", new Op("PATCH", "/api/v1/campaigns/stoplist/settings", new string[] {  }, "", false) },
            { "downloadCampaignCostExpenses", new Op("GET", "/api/v1/campaigns/cost/expenses.csv", new string[] {  }, "", true) },
            { "listCampaignCostExpenses", new Op("GET", "/api/v1/campaigns/cost/expenses", new string[] {  }, "", false) },
            { "forecastCampaignCost", new Op("GET", "/api/v1/campaigns/{campaignId}/cost/forecast", new string[] { "campaignId" }, "", false) },
            { "getCampaignCostActual", new Op("GET", "/api/v1/campaigns/{campaignId}/cost/actual", new string[] { "campaignId" }, "", false) },
            { "retryFailedCampaign", new Op("POST", "/api/v1/campaigns/{campaignId}/retry-failed", new string[] { "campaignId" }, "", false) },
            { "validateCampaignVariables", new Op("POST", "/api/v1/campaigns/{campaignId}/validate-variables", new string[] { "campaignId" }, "", false) },
        };
    }
}
