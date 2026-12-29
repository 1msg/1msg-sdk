package io.onemsg.sdk

import java.net.URI
import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.charset.StandardCharsets

class PlatformError(val status: Int, val responseBody: String) extends Exception(s"Platform API HTTP $status")

/** Platform API client. Bearer API key, not the WhatsApp channel token. */
class PlatformClient(rawKey: String, rawBase: String = "https://api.1msg.io") {
  val apiKey: String = rawKey.trim
  val baseUrl: String = (if (rawBase == null || rawBase.trim.isEmpty) "https://api.1msg.io" else rawBase).replaceAll("/+$", "")
  require(apiKey.nonEmpty, "apiKey is required")
  private val http = HttpClient.newHttpClient()

  def call(operationId: String, path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = {
    val spec = PlatformClient.operations(operationId)
    var urlPath = spec.path
    spec.pathParams.foreach { name =>
      val value = path.getOrElse(name, throw new IllegalArgumentException(s"missing path param $name"))
      urlPath = urlPath.replace("{" + name + "}", URLEncoder.encode(value, StandardCharsets.UTF_8))
    }
    val queryText = query.map { case (key, value) =>
      URLEncoder.encode(key, StandardCharsets.UTF_8) + "=" + URLEncoder.encode(value, StandardCharsets.UTF_8)
    }.mkString("&")
    val endpoint = baseUrl + urlPath + (if (queryText.isEmpty) "" else "?" + queryText)
    val builder = HttpRequest.newBuilder(URI.create(endpoint))
      .header("Authorization", "Bearer " + apiKey).header("Accept", if (spec.text) "*/*" else "application/json")
    val boundary = "1msg-platform-upload"
    val request = body match {
      case Some(content) if spec.upload.nonEmpty => builder.header("Content-Type", "multipart/form-data; boundary=" + boundary).method(spec.method, HttpRequest.BodyPublishers.ofString("--" + boundary + "\r\nContent-Disposition: form-data; name=\"" + spec.upload + "\"; filename=\"" + spec.upload + ".csv\"\r\nContent-Type: text/csv\r\n\r\n" + content + "\r\n--" + boundary + "--\r\n")).build()
      case Some(json) => builder.header("Content-Type", "application/json").method(spec.method, HttpRequest.BodyPublishers.ofString(json)).build()
      case None => builder.method(spec.method, HttpRequest.BodyPublishers.noBody()).build()
    }
    val response = http.send(request, HttpResponse.BodyHandlers.ofString())
    if (response.statusCode() < 200 || response.statusCode() >= 300) throw new PlatformError(response.statusCode(), response.body())
    response.body()
  }

  def listInboxChannels(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listInboxChannels", path, query, body)
  def listInboxChannelAssignees(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listInboxChannelAssignees", path, query, body)
  def listInboxConversations(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listInboxConversations", path, query, body)
  def searchInboxConversations(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("searchInboxConversations", path, query, body)
  def countInboxConversations(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("countInboxConversations", path, query, body)
  def getInboxConversation(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("getInboxConversation", path, query, body)
  def updateInboxConversationStatus(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("updateInboxConversationStatus", path, query, body)
  def updateInboxConversationAssignee(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("updateInboxConversationAssignee", path, query, body)
  def listInboxConversationMessages(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listInboxConversationMessages", path, query, body)
  def blockInboxContact(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("blockInboxContact", path, query, body)
  def unblockInboxContact(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("unblockInboxContact", path, query, body)
  def renameInboxConversation(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("renameInboxConversation", path, query, body)
  def listInboxContacts(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listInboxContacts", path, query, body)
  def getInboxWebhook(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("getInboxWebhook", path, query, body)
  def setInboxWebhook(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("setInboxWebhook", path, query, body)
  def deleteInboxWebhook(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("deleteInboxWebhook", path, query, body)
  def rotateInboxWebhookSecret(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("rotateInboxWebhookSecret", path, query, body)
  def listCampaignSegments(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignSegments", path, query, body)
  def createCampaignSegment(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("createCampaignSegment", path, query, body)
  def getCampaignSegment(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("getCampaignSegment", path, query, body)
  def updateCampaignSegment(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("updateCampaignSegment", path, query, body)
  def deleteCampaignSegment(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("deleteCampaignSegment", path, query, body)
  def listCampaignSegmentMembers(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignSegmentMembers", path, query, body)
  def addCampaignSegmentMembers(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("addCampaignSegmentMembers", path, query, body)
  def replaceCampaignSegmentMembers(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("replaceCampaignSegmentMembers", path, query, body)
  def removeCampaignSegmentMembers(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("removeCampaignSegmentMembers", path, query, body)
  def updateCampaignSegmentMember(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("updateCampaignSegmentMember", path, query, body)
  def listCampaigns(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaigns", path, query, body)
  def createCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("createCampaign", path, query, body)
  def getCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("getCampaign", path, query, body)
  def updateCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("updateCampaign", path, query, body)
  def previewCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("previewCampaign", path, query, body)
  def sendCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("sendCampaign", path, query, body)
  def scheduleCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("scheduleCampaign", path, query, body)
  def unscheduleCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("unscheduleCampaign", path, query, body)
  def pauseCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("pauseCampaign", path, query, body)
  def resumeCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("resumeCampaign", path, query, body)
  def completeCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("completeCampaign", path, query, body)
  def testCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("testCampaign", path, query, body)
  def getCampaignAnalytics(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("getCampaignAnalytics", path, query, body)
  def listCampaignAnalyticsRecipients(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignAnalyticsRecipients", path, query, body)
  def listCampaignAnalyticsReplies(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignAnalyticsReplies", path, query, body)
  def listCampaignAnalyticsErrors(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignAnalyticsErrors", path, query, body)
  def previewCampaignSegment(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("previewCampaignSegment", path, query, body)
  def materializeCampaignSegment(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("materializeCampaignSegment", path, query, body)
  def importCampaignSegmentFromRules(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("importCampaignSegmentFromRules", path, query, body)
  def downloadCampaignSegmentMembersTemplate(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("downloadCampaignSegmentMembersTemplate", path, query, body)
  def exportCampaignSegmentMembers(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("exportCampaignSegmentMembers", path, query, body)
  def importCampaignSegmentMembers(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("importCampaignSegmentMembers", path, query, body)
  def listCampaignStoplist(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignStoplist", path, query, body)
  def addCampaignStoplistEntry(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("addCampaignStoplistEntry", path, query, body)
  def removeCampaignStoplistEntry(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("removeCampaignStoplistEntry", path, query, body)
  def listCampaignStoplistKeywords(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignStoplistKeywords", path, query, body)
  def addCampaignStoplistKeyword(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("addCampaignStoplistKeyword", path, query, body)
  def deleteCampaignStoplistKeyword(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("deleteCampaignStoplistKeyword", path, query, body)
  def getCampaignStoplistSettings(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("getCampaignStoplistSettings", path, query, body)
  def updateCampaignStoplistSettings(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("updateCampaignStoplistSettings", path, query, body)
  def downloadCampaignCostExpenses(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("downloadCampaignCostExpenses", path, query, body)
  def listCampaignCostExpenses(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("listCampaignCostExpenses", path, query, body)
  def forecastCampaignCost(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("forecastCampaignCost", path, query, body)
  def getCampaignCostActual(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("getCampaignCostActual", path, query, body)
  def retryFailedCampaign(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("retryFailedCampaign", path, query, body)
  def validateCampaignVariables(path: Map[String, String] = Map.empty, query: Map[String, String] = Map.empty, body: Option[String] = None): String = call("validateCampaignVariables", path, query, body)
}

private case class Op(method: String, path: String, pathParams: Seq[String], upload: String, text: Boolean)

object PlatformClient {
  private val operations: Map[String, Op] = Map(
    "listInboxChannels" -> Op("GET", "/api/v1/inbox/channels", Seq(), "", false),
    "listInboxChannelAssignees" -> Op("GET", "/api/v1/inbox/channels/{channelId}/assignees", Seq("channelId"), "", false),
    "listInboxConversations" -> Op("GET", "/api/v1/inbox/conversations", Seq(), "", false),
    "searchInboxConversations" -> Op("GET", "/api/v1/inbox/conversations/search", Seq(), "", false),
    "countInboxConversations" -> Op("GET", "/api/v1/inbox/conversations/counts", Seq(), "", false),
    "getInboxConversation" -> Op("GET", "/api/v1/inbox/conversations/{conversationId}", Seq("conversationId"), "", false),
    "updateInboxConversationStatus" -> Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/status", Seq("conversationId"), "", false),
    "updateInboxConversationAssignee" -> Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/assignee", Seq("conversationId"), "", false),
    "listInboxConversationMessages" -> Op("GET", "/api/v1/inbox/conversations/{conversationId}/messages", Seq("conversationId"), "", false),
    "blockInboxContact" -> Op("POST", "/api/v1/inbox/conversations/{conversationId}/block", Seq("conversationId"), "", false),
    "unblockInboxContact" -> Op("POST", "/api/v1/inbox/conversations/{conversationId}/unblock", Seq("conversationId"), "", false),
    "renameInboxConversation" -> Op("PATCH", "/api/v1/inbox/conversations/{conversationId}/title", Seq("conversationId"), "", false),
    "listInboxContacts" -> Op("GET", "/api/v1/inbox/contacts", Seq(), "", false),
    "getInboxWebhook" -> Op("GET", "/api/v1/inbox/webhook", Seq(), "", false),
    "setInboxWebhook" -> Op("PUT", "/api/v1/inbox/webhook", Seq(), "", false),
    "deleteInboxWebhook" -> Op("DELETE", "/api/v1/inbox/webhook", Seq(), "", false),
    "rotateInboxWebhookSecret" -> Op("POST", "/api/v1/inbox/webhook/secret", Seq(), "", false),
    "listCampaignSegments" -> Op("GET", "/api/v1/campaigns/segments", Seq(), "", false),
    "createCampaignSegment" -> Op("POST", "/api/v1/campaigns/segments", Seq(), "", false),
    "getCampaignSegment" -> Op("GET", "/api/v1/campaigns/segments/{segmentId}", Seq("segmentId"), "", false),
    "updateCampaignSegment" -> Op("PATCH", "/api/v1/campaigns/segments/{segmentId}", Seq("segmentId"), "", false),
    "deleteCampaignSegment" -> Op("DELETE", "/api/v1/campaigns/segments/{segmentId}", Seq("segmentId"), "", false),
    "listCampaignSegmentMembers" -> Op("GET", "/api/v1/campaigns/segments/{segmentId}/members", Seq("segmentId"), "", false),
    "addCampaignSegmentMembers" -> Op("POST", "/api/v1/campaigns/segments/{segmentId}/members", Seq("segmentId"), "", false),
    "replaceCampaignSegmentMembers" -> Op("PUT", "/api/v1/campaigns/segments/{segmentId}/members", Seq("segmentId"), "", false),
    "removeCampaignSegmentMembers" -> Op("DELETE", "/api/v1/campaigns/segments/{segmentId}/members", Seq("segmentId"), "", false),
    "updateCampaignSegmentMember" -> Op("PATCH", "/api/v1/campaigns/segments/{segmentId}/members/{memberId}", Seq("segmentId", "memberId"), "", false),
    "listCampaigns" -> Op("GET", "/api/v1/campaigns", Seq(), "", false),
    "createCampaign" -> Op("POST", "/api/v1/campaigns", Seq(), "", false),
    "getCampaign" -> Op("GET", "/api/v1/campaigns/{campaignId}", Seq("campaignId"), "", false),
    "updateCampaign" -> Op("PATCH", "/api/v1/campaigns/{campaignId}", Seq("campaignId"), "", false),
    "previewCampaign" -> Op("GET", "/api/v1/campaigns/{campaignId}/preview", Seq("campaignId"), "", false),
    "sendCampaign" -> Op("POST", "/api/v1/campaigns/{campaignId}/send", Seq("campaignId"), "", false),
    "scheduleCampaign" -> Op("PATCH", "/api/v1/campaigns/{campaignId}/schedule", Seq("campaignId"), "", false),
    "unscheduleCampaign" -> Op("POST", "/api/v1/campaigns/{campaignId}/unschedule", Seq("campaignId"), "", false),
    "pauseCampaign" -> Op("POST", "/api/v1/campaigns/{campaignId}/pause", Seq("campaignId"), "", false),
    "resumeCampaign" -> Op("POST", "/api/v1/campaigns/{campaignId}/resume", Seq("campaignId"), "", false),
    "completeCampaign" -> Op("POST", "/api/v1/campaigns/{campaignId}/complete", Seq("campaignId"), "", false),
    "testCampaign" -> Op("POST", "/api/v1/campaigns/{campaignId}/test", Seq("campaignId"), "", false),
    "getCampaignAnalytics" -> Op("GET", "/api/v1/campaigns/{campaignId}/analytics", Seq("campaignId"), "", false),
    "listCampaignAnalyticsRecipients" -> Op("GET", "/api/v1/campaigns/{campaignId}/analytics/recipients", Seq("campaignId"), "", false),
    "listCampaignAnalyticsReplies" -> Op("GET", "/api/v1/campaigns/{campaignId}/analytics/replies", Seq("campaignId"), "", false),
    "listCampaignAnalyticsErrors" -> Op("GET", "/api/v1/campaigns/{campaignId}/analytics/errors", Seq("campaignId"), "", false),
    "previewCampaignSegment" -> Op("POST", "/api/v1/campaigns/segments/preview", Seq(), "", false),
    "materializeCampaignSegment" -> Op("POST", "/api/v1/campaigns/segments/{segmentId}/materialize", Seq("segmentId"), "", false),
    "importCampaignSegmentFromRules" -> Op("POST", "/api/v1/campaigns/segments/{segmentId}/import-from-rules", Seq("segmentId"), "", false),
    "downloadCampaignSegmentMembersTemplate" -> Op("GET", "/api/v1/campaigns/segments/members/template", Seq(), "", true),
    "exportCampaignSegmentMembers" -> Op("GET", "/api/v1/campaigns/segments/{segmentId}/members/export", Seq("segmentId"), "", true),
    "importCampaignSegmentMembers" -> Op("POST", "/api/v1/campaigns/segments/{segmentId}/members/import", Seq("segmentId"), "file", false),
    "listCampaignStoplist" -> Op("GET", "/api/v1/campaigns/stoplist", Seq(), "", false),
    "addCampaignStoplistEntry" -> Op("POST", "/api/v1/campaigns/stoplist", Seq(), "", false),
    "removeCampaignStoplistEntry" -> Op("DELETE", "/api/v1/campaigns/stoplist", Seq(), "", false),
    "listCampaignStoplistKeywords" -> Op("GET", "/api/v1/campaigns/stoplist/keywords", Seq(), "", false),
    "addCampaignStoplistKeyword" -> Op("POST", "/api/v1/campaigns/stoplist/keywords", Seq(), "", false),
    "deleteCampaignStoplistKeyword" -> Op("DELETE", "/api/v1/campaigns/stoplist/keywords/{keywordId}", Seq("keywordId"), "", false),
    "getCampaignStoplistSettings" -> Op("GET", "/api/v1/campaigns/stoplist/settings", Seq(), "", false),
    "updateCampaignStoplistSettings" -> Op("PATCH", "/api/v1/campaigns/stoplist/settings", Seq(), "", false),
    "downloadCampaignCostExpenses" -> Op("GET", "/api/v1/campaigns/cost/expenses.csv", Seq(), "", true),
    "listCampaignCostExpenses" -> Op("GET", "/api/v1/campaigns/cost/expenses", Seq(), "", false),
    "forecastCampaignCost" -> Op("GET", "/api/v1/campaigns/{campaignId}/cost/forecast", Seq("campaignId"), "", false),
    "getCampaignCostActual" -> Op("GET", "/api/v1/campaigns/{campaignId}/cost/actual", Seq("campaignId"), "", false),
    "retryFailedCampaign" -> Op("POST", "/api/v1/campaigns/{campaignId}/retry-failed", Seq("campaignId"), "", false),
    "validateCampaignVariables" -> Op("POST", "/api/v1/campaigns/{campaignId}/validate-variables", Seq("campaignId"), "", false),
  )
}
