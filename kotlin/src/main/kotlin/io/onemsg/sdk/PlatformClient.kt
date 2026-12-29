package io.onemsg.sdk

import java.net.URLEncoder
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

class PlatformError(val status: Int, val responseBody: String) : Exception("Platform API HTTP $status")

/** Platform API client. Bearer API key, not the WhatsApp channel token. */
class PlatformClient(apiKey: String, baseUrl: String = "https://api.1msg.io") {
    private val apiKey: String = apiKey.trim()
    private val baseUrl: String = (if (baseUrl.isBlank()) "https://api.1msg.io" else baseUrl).trimEnd('/')
    private val http = OkHttpClient()

    init { require(this.apiKey.isNotEmpty()) { "apiKey is required" } }

    fun call(operationId: String, path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String {
        val spec = operations.getValue(operationId)
        var urlPath = spec.path
        for (name in spec.pathParams) {
            val value = path[name] ?: throw IllegalArgumentException("missing path param $name")
            urlPath = urlPath.replace("{$name}", URLEncoder.encode(value, "UTF-8"))
        }
        val queryText = query.entries.joinToString("&") { (key, value) ->
            URLEncoder.encode(key, "UTF-8") + "=" + URLEncoder.encode(value, "UTF-8")
        }
        val endpoint = baseUrl + urlPath + if (queryText.isEmpty()) "" else "?$queryText"
        val boundary = "1msg-platform-upload"
        val payload = when {
            body != null && spec.upload.isNotEmpty() -> ("--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + spec.upload + "\"; filename=\"" + spec.upload + ".csv\"\r\nContent-Type: text/csv\r\n\r\n" + body + "\r\n--" + boundary + "--\r\n").toRequestBody("multipart/form-data; boundary=$boundary".toMediaType())
            body != null -> body.toRequestBody("application/json".toMediaType())
            spec.method == "POST" || spec.method == "PUT" || spec.method == "PATCH" ->
                "".toRequestBody("application/json".toMediaType())
            else -> null
        }
        val request = Request.Builder().url(endpoint)
            .header("Authorization", "Bearer $apiKey").header("Accept", if (spec.text) "*/*" else "application/json")
            .method(spec.method, payload).build()
        http.newCall(request).execute().use { response ->
            val text = response.body.string()
            if (!response.isSuccessful) throw PlatformError(response.code, text)
            return text
        }
    }

    fun listInboxChannels(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listInboxChannels", path, query, body)
    fun listInboxChannelAssignees(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listInboxChannelAssignees", path, query, body)
    fun listInboxConversations(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listInboxConversations", path, query, body)
    fun searchInboxConversations(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("searchInboxConversations", path, query, body)
    fun countInboxConversations(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("countInboxConversations", path, query, body)
    fun getInboxConversation(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("getInboxConversation", path, query, body)
    fun updateInboxConversationStatus(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("updateInboxConversationStatus", path, query, body)
    fun updateInboxConversationAssignee(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("updateInboxConversationAssignee", path, query, body)
    fun listInboxConversationMessages(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listInboxConversationMessages", path, query, body)
    fun blockInboxContact(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("blockInboxContact", path, query, body)
    fun unblockInboxContact(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("unblockInboxContact", path, query, body)
    fun renameInboxConversation(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("renameInboxConversation", path, query, body)
    fun listInboxContacts(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listInboxContacts", path, query, body)
    fun getInboxWebhook(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("getInboxWebhook", path, query, body)
    fun setInboxWebhook(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("setInboxWebhook", path, query, body)
    fun deleteInboxWebhook(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("deleteInboxWebhook", path, query, body)
    fun rotateInboxWebhookSecret(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("rotateInboxWebhookSecret", path, query, body)
    fun listCampaignSegments(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignSegments", path, query, body)
    fun createCampaignSegment(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("createCampaignSegment", path, query, body)
    fun getCampaignSegment(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("getCampaignSegment", path, query, body)
    fun updateCampaignSegment(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("updateCampaignSegment", path, query, body)
    fun deleteCampaignSegment(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("deleteCampaignSegment", path, query, body)
    fun listCampaignSegmentMembers(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignSegmentMembers", path, query, body)
    fun addCampaignSegmentMembers(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("addCampaignSegmentMembers", path, query, body)
    fun replaceCampaignSegmentMembers(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("replaceCampaignSegmentMembers", path, query, body)
    fun removeCampaignSegmentMembers(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("removeCampaignSegmentMembers", path, query, body)
    fun updateCampaignSegmentMember(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("updateCampaignSegmentMember", path, query, body)
    fun listCampaigns(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaigns", path, query, body)
    fun createCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("createCampaign", path, query, body)
    fun getCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("getCampaign", path, query, body)
    fun updateCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("updateCampaign", path, query, body)
    fun previewCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("previewCampaign", path, query, body)
    fun sendCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("sendCampaign", path, query, body)
    fun scheduleCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("scheduleCampaign", path, query, body)
    fun unscheduleCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("unscheduleCampaign", path, query, body)
    fun pauseCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("pauseCampaign", path, query, body)
    fun resumeCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("resumeCampaign", path, query, body)
    fun completeCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("completeCampaign", path, query, body)
    fun testCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("testCampaign", path, query, body)
    fun getCampaignAnalytics(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("getCampaignAnalytics", path, query, body)
    fun listCampaignAnalyticsRecipients(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignAnalyticsRecipients", path, query, body)
    fun listCampaignAnalyticsReplies(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignAnalyticsReplies", path, query, body)
    fun listCampaignAnalyticsErrors(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignAnalyticsErrors", path, query, body)
    fun previewCampaignSegment(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("previewCampaignSegment", path, query, body)
    fun materializeCampaignSegment(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("materializeCampaignSegment", path, query, body)
    fun importCampaignSegmentFromRules(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("importCampaignSegmentFromRules", path, query, body)
    fun downloadCampaignSegmentMembersTemplate(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("downloadCampaignSegmentMembersTemplate", path, query, body)
    fun exportCampaignSegmentMembers(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("exportCampaignSegmentMembers", path, query, body)
    fun importCampaignSegmentMembers(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("importCampaignSegmentMembers", path, query, body)
    fun listCampaignStoplist(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignStoplist", path, query, body)
    fun addCampaignStoplistEntry(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("addCampaignStoplistEntry", path, query, body)
    fun removeCampaignStoplistEntry(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("removeCampaignStoplistEntry", path, query, body)
    fun listCampaignStoplistKeywords(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignStoplistKeywords", path, query, body)
    fun addCampaignStoplistKeyword(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("addCampaignStoplistKeyword", path, query, body)
    fun deleteCampaignStoplistKeyword(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("deleteCampaignStoplistKeyword", path, query, body)
    fun getCampaignStoplistSettings(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("getCampaignStoplistSettings", path, query, body)
    fun updateCampaignStoplistSettings(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("updateCampaignStoplistSettings", path, query, body)
    fun downloadCampaignCostExpenses(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("downloadCampaignCostExpenses", path, query, body)
    fun listCampaignCostExpenses(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("listCampaignCostExpenses", path, query, body)
    fun forecastCampaignCost(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("forecastCampaignCost", path, query, body)
    fun getCampaignCostActual(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("getCampaignCostActual", path, query, body)
    fun retryFailedCampaign(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("retryFailedCampaign", path, query, body)
    fun validateCampaignVariables(path: Map<String, String> = emptyMap(), query: Map<String, String> = emptyMap(), body: String? = null): String = call("validateCampaignVariables", path, query, body)
}

private data class Op(val method: String, val path: String, val pathParams: List<String>, val upload: String, val text: Boolean)

private val operations = mapOf(
        "listInboxChannels" to Op("GET", "/api/v1/inbox/channels", listOf(), "", false),
        "listInboxChannelAssignees" to Op("GET", "/api/v1/inbox/channels/{channelId}/assignees", listOf("channelId"), "", false),
        "listInboxConversations" to Op("GET", "/api/v1/inbox/conversations", listOf(), "", false),
        "searchInboxConversations" to Op("GET", "/api/v1/inbox/conversations/search", listOf(), "", false),
        "countInboxConversations" to Op("GET", "/api/v1/inbox/conversations/counts", listOf(), "", false),
        "getInboxConversation" to Op("GET", "/api/v1/inbox/conversations/{conversationId}", listOf("conversationId"), "", false),
        "updateInboxConversationStatus" to Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/status", listOf("conversationId"), "", false),
        "updateInboxConversationAssignee" to Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/assignee", listOf("conversationId"), "", false),
        "listInboxConversationMessages" to Op("GET", "/api/v1/inbox/conversations/{conversationId}/messages", listOf("conversationId"), "", false),
        "blockInboxContact" to Op("POST", "/api/v1/inbox/conversations/{conversationId}/block", listOf("conversationId"), "", false),
        "unblockInboxContact" to Op("POST", "/api/v1/inbox/conversations/{conversationId}/unblock", listOf("conversationId"), "", false),
        "renameInboxConversation" to Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/title", listOf("conversationId"), "", false),
        "listInboxContacts" to Op("GET", "/api/v1/inbox/contacts", listOf(), "", false),
        "getInboxWebhook" to Op("GET", "/api/v1/inbox/webhook", listOf(), "", false),
        "setInboxWebhook" to Op("PUT", "/api/v1/inbox/webhook", listOf(), "", false),
        "deleteInboxWebhook" to Op("DELETE", "/api/v1/inbox/webhook", listOf(), "", false),
        "rotateInboxWebhookSecret" to Op("POST", "/api/v1/inbox/webhook/secret", listOf(), "", false),
        "listCampaignSegments" to Op("GET", "/api/v1/campaigns/segments", listOf(), "", false),
        "createCampaignSegment" to Op("POST", "/api/v1/campaigns/segments", listOf(), "", false),
        "getCampaignSegment" to Op("GET", "/api/v1/campaigns/segments/{segmentId}", listOf("segmentId"), "", false),
        "updateCampaignSegment" to Op("PATCH", "/api/v1/campaigns/segments/{segmentId}", listOf("segmentId"), "", false),
        "deleteCampaignSegment" to Op("DELETE", "/api/v1/campaigns/segments/{segmentId}", listOf("segmentId"), "", false),
        "listCampaignSegmentMembers" to Op("GET", "/api/v1/campaigns/segments/{segmentId}/members", listOf("segmentId"), "", false),
        "addCampaignSegmentMembers" to Op("POST", "/api/v1/campaigns/segments/{segmentId}/members", listOf("segmentId"), "", false),
        "replaceCampaignSegmentMembers" to Op("PUT", "/api/v1/campaigns/segments/{segmentId}/members", listOf("segmentId"), "", false),
        "removeCampaignSegmentMembers" to Op("DELETE", "/api/v1/campaigns/segments/{segmentId}/members", listOf("segmentId"), "", false),
        "updateCampaignSegmentMember" to Op("PATCH", "/api/v1/campaigns/segments/{segmentId}/members/{memberId}", listOf("segmentId", "memberId"), "", false),
        "listCampaigns" to Op("GET", "/api/v1/campaigns", listOf(), "", false),
        "createCampaign" to Op("POST", "/api/v1/campaigns", listOf(), "", false),
        "getCampaign" to Op("GET", "/api/v1/campaigns/{campaignId}", listOf("campaignId"), "", false),
        "updateCampaign" to Op("PATCH", "/api/v1/campaigns/{campaignId}", listOf("campaignId"), "", false),
        "previewCampaign" to Op("GET", "/api/v1/campaigns/{campaignId}/preview", listOf("campaignId"), "", false),
        "sendCampaign" to Op("POST", "/api/v1/campaigns/{campaignId}/send", listOf("campaignId"), "", false),
        "scheduleCampaign" to Op("PATCH", "/api/v1/campaigns/{campaignId}/schedule", listOf("campaignId"), "", false),
        "unscheduleCampaign" to Op("POST", "/api/v1/campaigns/{campaignId}/unschedule", listOf("campaignId"), "", false),
        "pauseCampaign" to Op("POST", "/api/v1/campaigns/{campaignId}/pause", listOf("campaignId"), "", false),
        "resumeCampaign" to Op("POST", "/api/v1/campaigns/{campaignId}/resume", listOf("campaignId"), "", false),
        "completeCampaign" to Op("POST", "/api/v1/campaigns/{campaignId}/complete", listOf("campaignId"), "", false),
        "testCampaign" to Op("POST", "/api/v1/campaigns/{campaignId}/test", listOf("campaignId"), "", false),
        "getCampaignAnalytics" to Op("GET", "/api/v1/campaigns/{campaignId}/analytics", listOf("campaignId"), "", false),
        "listCampaignAnalyticsRecipients" to Op("GET", "/api/v1/campaigns/{campaignId}/analytics/recipients", listOf("campaignId"), "", false),
        "listCampaignAnalyticsReplies" to Op("GET", "/api/v1/campaigns/{campaignId}/analytics/replies", listOf("campaignId"), "", false),
        "listCampaignAnalyticsErrors" to Op("GET", "/api/v1/campaigns/{campaignId}/analytics/errors", listOf("campaignId"), "", false),
        "previewCampaignSegment" to Op("POST", "/api/v1/campaigns/segments/preview", listOf(), "", false),
        "materializeCampaignSegment" to Op("POST", "/api/v1/campaigns/segments/{segmentId}/materialize", listOf("segmentId"), "", false),
        "importCampaignSegmentFromRules" to Op("POST", "/api/v1/campaigns/segments/{segmentId}/import-from-rules", listOf("segmentId"), "", false),
        "downloadCampaignSegmentMembersTemplate" to Op("GET", "/api/v1/campaigns/segments/members/template", listOf(), "", true),
        "exportCampaignSegmentMembers" to Op("GET", "/api/v1/campaigns/segments/{segmentId}/members/export", listOf("segmentId"), "", true),
        "importCampaignSegmentMembers" to Op("POST", "/api/v1/campaigns/segments/{segmentId}/members/import", listOf("segmentId"), "file", false),
        "listCampaignStoplist" to Op("GET", "/api/v1/campaigns/stoplist", listOf(), "", false),
        "addCampaignStoplistEntry" to Op("POST", "/api/v1/campaigns/stoplist", listOf(), "", false),
        "removeCampaignStoplistEntry" to Op("DELETE", "/api/v1/campaigns/stoplist", listOf(), "", false),
        "listCampaignStoplistKeywords" to Op("GET", "/api/v1/campaigns/stoplist/keywords", listOf(), "", false),
        "addCampaignStoplistKeyword" to Op("POST", "/api/v1/campaigns/stoplist/keywords", listOf(), "", false),
        "deleteCampaignStoplistKeyword" to Op("DELETE", "/api/v1/campaigns/stoplist/keywords/{keywordId}", listOf("keywordId"), "", false),
        "getCampaignStoplistSettings" to Op("GET", "/api/v1/campaigns/stoplist/settings", listOf(), "", false),
        "updateCampaignStoplistSettings" to Op("PATCH", "/api/v1/campaigns/stoplist/settings", listOf(), "", false),
        "downloadCampaignCostExpenses" to Op("GET", "/api/v1/campaigns/cost/expenses.csv", listOf(), "", true),
        "listCampaignCostExpenses" to Op("GET", "/api/v1/campaigns/cost/expenses", listOf(), "", false),
        "forecastCampaignCost" to Op("GET", "/api/v1/campaigns/{campaignId}/cost/forecast", listOf("campaignId"), "", false),
        "getCampaignCostActual" to Op("GET", "/api/v1/campaigns/{campaignId}/cost/actual", listOf("campaignId"), "", false),
        "retryFailedCampaign" to Op("POST", "/api/v1/campaigns/{campaignId}/retry-failed", listOf("campaignId"), "", false),
        "validateCampaignVariables" to Op("POST", "/api/v1/campaigns/{campaignId}/validate-variables", listOf("campaignId"), "", false),
)
