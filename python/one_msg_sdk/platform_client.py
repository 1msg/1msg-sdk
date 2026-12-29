"""1MSG Platform API client. Bearer API key, not the WhatsApp channel token."""
import json
import urllib.error
import urllib.parse
import urllib.request

OPERATIONS = {item["id"]: item for item in json.loads("[{\"id\":\"listInboxChannels\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/channels\",\"pathParams\":[]},{\"id\":\"listInboxChannelAssignees\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/channels/{channelId}/assignees\",\"pathParams\":[\"channelId\"]},{\"id\":\"listInboxConversations\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/conversations\",\"pathParams\":[]},{\"id\":\"searchInboxConversations\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/conversations/search\",\"pathParams\":[]},{\"id\":\"countInboxConversations\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/conversations/counts\",\"pathParams\":[]},{\"id\":\"getInboxConversation\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/conversations/{conversationId}\",\"pathParams\":[\"conversationId\"]},{\"id\":\"updateInboxConversationStatus\",\"method\":\"PATCH\",\"path\":\"/api/v1/inbox/conversations/{conversationId}/status\",\"pathParams\":[\"conversationId\"]},{\"id\":\"updateInboxConversationAssignee\",\"method\":\"PATCH\",\"path\":\"/api/v1/inbox/conversations/{conversationId}/assignee\",\"pathParams\":[\"conversationId\"]},{\"id\":\"listInboxConversationMessages\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/conversations/{conversationId}/messages\",\"pathParams\":[\"conversationId\"]},{\"id\":\"blockInboxContact\",\"method\":\"POST\",\"path\":\"/api/v1/inbox/conversations/{conversationId}/block\",\"pathParams\":[\"conversationId\"]},{\"id\":\"unblockInboxContact\",\"method\":\"POST\",\"path\":\"/api/v1/inbox/conversations/{conversationId}/unblock\",\"pathParams\":[\"conversationId\"]},{\"id\":\"renameInboxConversation\",\"method\":\"PATCH\",\"path\":\"/api/v1/inbox/conversations/{conversationId}/title\",\"pathParams\":[\"conversationId\"]},{\"id\":\"listInboxContacts\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/contacts\",\"pathParams\":[]},{\"id\":\"getInboxWebhook\",\"method\":\"GET\",\"path\":\"/api/v1/inbox/webhook\",\"pathParams\":[]},{\"id\":\"setInboxWebhook\",\"method\":\"PUT\",\"path\":\"/api/v1/inbox/webhook\",\"pathParams\":[]},{\"id\":\"deleteInboxWebhook\",\"method\":\"DELETE\",\"path\":\"/api/v1/inbox/webhook\",\"pathParams\":[]},{\"id\":\"rotateInboxWebhookSecret\",\"method\":\"POST\",\"path\":\"/api/v1/inbox/webhook/secret\",\"pathParams\":[]},{\"id\":\"listCampaignSegments\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/segments\",\"pathParams\":[]},{\"id\":\"createCampaignSegment\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/segments\",\"pathParams\":[]},{\"id\":\"getCampaignSegment\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/segments/{segmentId}\",\"pathParams\":[\"segmentId\"]},{\"id\":\"updateCampaignSegment\",\"method\":\"PATCH\",\"path\":\"/api/v1/campaigns/segments/{segmentId}\",\"pathParams\":[\"segmentId\"]},{\"id\":\"deleteCampaignSegment\",\"method\":\"DELETE\",\"path\":\"/api/v1/campaigns/segments/{segmentId}\",\"pathParams\":[\"segmentId\"]},{\"id\":\"listCampaignSegmentMembers\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/members\",\"pathParams\":[\"segmentId\"]},{\"id\":\"addCampaignSegmentMembers\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/members\",\"pathParams\":[\"segmentId\"]},{\"id\":\"replaceCampaignSegmentMembers\",\"method\":\"PUT\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/members\",\"pathParams\":[\"segmentId\"]},{\"id\":\"removeCampaignSegmentMembers\",\"method\":\"DELETE\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/members\",\"pathParams\":[\"segmentId\"]},{\"id\":\"updateCampaignSegmentMember\",\"method\":\"PATCH\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/members/{memberId}\",\"pathParams\":[\"segmentId\",\"memberId\"]},{\"id\":\"listCampaigns\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns\",\"pathParams\":[]},{\"id\":\"createCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns\",\"pathParams\":[]},{\"id\":\"getCampaign\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}\",\"pathParams\":[\"campaignId\"]},{\"id\":\"updateCampaign\",\"method\":\"PATCH\",\"path\":\"/api/v1/campaigns/{campaignId}\",\"pathParams\":[\"campaignId\"]},{\"id\":\"previewCampaign\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}/preview\",\"pathParams\":[\"campaignId\"]},{\"id\":\"sendCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/send\",\"pathParams\":[\"campaignId\"]},{\"id\":\"scheduleCampaign\",\"method\":\"PATCH\",\"path\":\"/api/v1/campaigns/{campaignId}/schedule\",\"pathParams\":[\"campaignId\"]},{\"id\":\"unscheduleCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/unschedule\",\"pathParams\":[\"campaignId\"]},{\"id\":\"pauseCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/pause\",\"pathParams\":[\"campaignId\"]},{\"id\":\"resumeCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/resume\",\"pathParams\":[\"campaignId\"]},{\"id\":\"completeCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/complete\",\"pathParams\":[\"campaignId\"]},{\"id\":\"testCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/test\",\"pathParams\":[\"campaignId\"]},{\"id\":\"getCampaignAnalytics\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}/analytics\",\"pathParams\":[\"campaignId\"]},{\"id\":\"listCampaignAnalyticsRecipients\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}/analytics/recipients\",\"pathParams\":[\"campaignId\"]},{\"id\":\"listCampaignAnalyticsReplies\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}/analytics/replies\",\"pathParams\":[\"campaignId\"]},{\"id\":\"listCampaignAnalyticsErrors\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}/analytics/errors\",\"pathParams\":[\"campaignId\"]},{\"id\":\"previewCampaignSegment\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/segments/preview\",\"pathParams\":[]},{\"id\":\"materializeCampaignSegment\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/materialize\",\"pathParams\":[\"segmentId\"]},{\"id\":\"importCampaignSegmentFromRules\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/import-from-rules\",\"pathParams\":[\"segmentId\"]},{\"id\":\"downloadCampaignSegmentMembersTemplate\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/segments/members/template\",\"pathParams\":[],\"text\":true},{\"id\":\"exportCampaignSegmentMembers\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/members/export\",\"pathParams\":[\"segmentId\"],\"text\":true},{\"id\":\"importCampaignSegmentMembers\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/segments/{segmentId}/members/import\",\"pathParams\":[\"segmentId\"],\"upload\":\"file\"},{\"id\":\"listCampaignStoplist\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/stoplist\",\"pathParams\":[]},{\"id\":\"addCampaignStoplistEntry\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/stoplist\",\"pathParams\":[]},{\"id\":\"removeCampaignStoplistEntry\",\"method\":\"DELETE\",\"path\":\"/api/v1/campaigns/stoplist\",\"pathParams\":[]},{\"id\":\"listCampaignStoplistKeywords\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/stoplist/keywords\",\"pathParams\":[]},{\"id\":\"addCampaignStoplistKeyword\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/stoplist/keywords\",\"pathParams\":[]},{\"id\":\"deleteCampaignStoplistKeyword\",\"method\":\"DELETE\",\"path\":\"/api/v1/campaigns/stoplist/keywords/{keywordId}\",\"pathParams\":[\"keywordId\"]},{\"id\":\"getCampaignStoplistSettings\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/stoplist/settings\",\"pathParams\":[]},{\"id\":\"updateCampaignStoplistSettings\",\"method\":\"PATCH\",\"path\":\"/api/v1/campaigns/stoplist/settings\",\"pathParams\":[]},{\"id\":\"downloadCampaignCostExpenses\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/cost/expenses.csv\",\"pathParams\":[],\"text\":true},{\"id\":\"listCampaignCostExpenses\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/cost/expenses\",\"pathParams\":[]},{\"id\":\"forecastCampaignCost\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}/cost/forecast\",\"pathParams\":[\"campaignId\"]},{\"id\":\"getCampaignCostActual\",\"method\":\"GET\",\"path\":\"/api/v1/campaigns/{campaignId}/cost/actual\",\"pathParams\":[\"campaignId\"]},{\"id\":\"retryFailedCampaign\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/retry-failed\",\"pathParams\":[\"campaignId\"]},{\"id\":\"validateCampaignVariables\",\"method\":\"POST\",\"path\":\"/api/v1/campaigns/{campaignId}/validate-variables\",\"pathParams\":[\"campaignId\"]}]")}

class PlatformError(Exception):
    def __init__(self, status, body):
        super().__init__(f"Platform API HTTP {status}")
        self.status = status
        self.body = body

class PlatformClient:
    def __init__(self, api_key, base_url="https://api.1msg.io"):
        if not api_key or not str(api_key).strip():
            raise ValueError("api_key is required")
        self.api_key = str(api_key).strip()
        self.base_url = str(base_url).rstrip("/")

    def call(self, operation_id, path=None, query=None, body=None):
        spec = OPERATIONS[operation_id]
        url_path = spec["path"]
        for name in spec["pathParams"]:
            if not path or name not in path:
                raise ValueError(f"missing path param {name}")
            url_path = url_path.replace("{" + name + "}", urllib.parse.quote(str(path[name]), safe=""))
        pairs = []
        for key, value in (query or {}).items():
            if value is None:
                continue
            values = value if isinstance(value, list) else [value]
            for item in values:
                pairs.append((key, str(item)))
        url = self.base_url + url_path
        if pairs:
            url += "?" + urllib.parse.urlencode(pairs)
        data = None
        headers = {"Authorization": f"Bearer {self.api_key}", "Accept": "application/json"}
        if spec.get("text"):
            headers["Accept"] = "*/*"
        if body is not None and spec.get("upload"):
            field = spec["upload"]
            content = body[field] if isinstance(body, dict) else body
            if isinstance(content, str):
                content = content.encode()
            boundary = "1msg-platform-upload"
            head = f'--{boundary}\r\nContent-Disposition: form-data; name="{field}"; filename="{field}.csv"\r\nContent-Type: text/csv\r\n\r\n'
            data = head.encode() + bytes(content) + f"\r\n--{boundary}--\r\n".encode()
            headers["Content-Type"] = f"multipart/form-data; boundary={boundary}"
        elif body is not None:
            data = json.dumps(body).encode()
            headers["Content-Type"] = "application/json"
        request = urllib.request.Request(url, data=data, headers=headers, method=spec["method"])
        try:
            with urllib.request.urlopen(request) as response:
                raw = response.read().decode()
        except urllib.error.HTTPError as error:
            raise PlatformError(error.code, error.read().decode()) from None
        if spec.get("text"):
            return raw
        return json.loads(raw) if raw else None

    def list_inbox_channels(self, path=None, query=None, body=None):
        return self.call("listInboxChannels", path=path, query=query, body=body)

    def list_inbox_channel_assignees(self, path=None, query=None, body=None):
        return self.call("listInboxChannelAssignees", path=path, query=query, body=body)

    def list_inbox_conversations(self, path=None, query=None, body=None):
        return self.call("listInboxConversations", path=path, query=query, body=body)

    def search_inbox_conversations(self, path=None, query=None, body=None):
        return self.call("searchInboxConversations", path=path, query=query, body=body)

    def count_inbox_conversations(self, path=None, query=None, body=None):
        return self.call("countInboxConversations", path=path, query=query, body=body)

    def get_inbox_conversation(self, path=None, query=None, body=None):
        return self.call("getInboxConversation", path=path, query=query, body=body)

    def update_inbox_conversation_status(self, path=None, query=None, body=None):
        return self.call("updateInboxConversationStatus", path=path, query=query, body=body)

    def update_inbox_conversation_assignee(self, path=None, query=None, body=None):
        return self.call("updateInboxConversationAssignee", path=path, query=query, body=body)

    def list_inbox_conversation_messages(self, path=None, query=None, body=None):
        return self.call("listInboxConversationMessages", path=path, query=query, body=body)

    def block_inbox_contact(self, path=None, query=None, body=None):
        return self.call("blockInboxContact", path=path, query=query, body=body)

    def unblock_inbox_contact(self, path=None, query=None, body=None):
        return self.call("unblockInboxContact", path=path, query=query, body=body)

    def rename_inbox_conversation(self, path=None, query=None, body=None):
        return self.call("renameInboxConversation", path=path, query=query, body=body)

    def list_inbox_contacts(self, path=None, query=None, body=None):
        return self.call("listInboxContacts", path=path, query=query, body=body)

    def get_inbox_webhook(self, path=None, query=None, body=None):
        return self.call("getInboxWebhook", path=path, query=query, body=body)

    def set_inbox_webhook(self, path=None, query=None, body=None):
        return self.call("setInboxWebhook", path=path, query=query, body=body)

    def delete_inbox_webhook(self, path=None, query=None, body=None):
        return self.call("deleteInboxWebhook", path=path, query=query, body=body)

    def rotate_inbox_webhook_secret(self, path=None, query=None, body=None):
        return self.call("rotateInboxWebhookSecret", path=path, query=query, body=body)

    def list_campaign_segments(self, path=None, query=None, body=None):
        return self.call("listCampaignSegments", path=path, query=query, body=body)

    def create_campaign_segment(self, path=None, query=None, body=None):
        return self.call("createCampaignSegment", path=path, query=query, body=body)

    def get_campaign_segment(self, path=None, query=None, body=None):
        return self.call("getCampaignSegment", path=path, query=query, body=body)

    def update_campaign_segment(self, path=None, query=None, body=None):
        return self.call("updateCampaignSegment", path=path, query=query, body=body)

    def delete_campaign_segment(self, path=None, query=None, body=None):
        return self.call("deleteCampaignSegment", path=path, query=query, body=body)

    def list_campaign_segment_members(self, path=None, query=None, body=None):
        return self.call("listCampaignSegmentMembers", path=path, query=query, body=body)

    def add_campaign_segment_members(self, path=None, query=None, body=None):
        return self.call("addCampaignSegmentMembers", path=path, query=query, body=body)

    def replace_campaign_segment_members(self, path=None, query=None, body=None):
        return self.call("replaceCampaignSegmentMembers", path=path, query=query, body=body)

    def remove_campaign_segment_members(self, path=None, query=None, body=None):
        return self.call("removeCampaignSegmentMembers", path=path, query=query, body=body)

    def update_campaign_segment_member(self, path=None, query=None, body=None):
        return self.call("updateCampaignSegmentMember", path=path, query=query, body=body)

    def list_campaigns(self, path=None, query=None, body=None):
        return self.call("listCampaigns", path=path, query=query, body=body)

    def create_campaign(self, path=None, query=None, body=None):
        return self.call("createCampaign", path=path, query=query, body=body)

    def get_campaign(self, path=None, query=None, body=None):
        return self.call("getCampaign", path=path, query=query, body=body)

    def update_campaign(self, path=None, query=None, body=None):
        return self.call("updateCampaign", path=path, query=query, body=body)

    def preview_campaign(self, path=None, query=None, body=None):
        return self.call("previewCampaign", path=path, query=query, body=body)

    def send_campaign(self, path=None, query=None, body=None):
        return self.call("sendCampaign", path=path, query=query, body=body)

    def schedule_campaign(self, path=None, query=None, body=None):
        return self.call("scheduleCampaign", path=path, query=query, body=body)

    def unschedule_campaign(self, path=None, query=None, body=None):
        return self.call("unscheduleCampaign", path=path, query=query, body=body)

    def pause_campaign(self, path=None, query=None, body=None):
        return self.call("pauseCampaign", path=path, query=query, body=body)

    def resume_campaign(self, path=None, query=None, body=None):
        return self.call("resumeCampaign", path=path, query=query, body=body)

    def complete_campaign(self, path=None, query=None, body=None):
        return self.call("completeCampaign", path=path, query=query, body=body)

    def test_campaign(self, path=None, query=None, body=None):
        return self.call("testCampaign", path=path, query=query, body=body)

    def get_campaign_analytics(self, path=None, query=None, body=None):
        return self.call("getCampaignAnalytics", path=path, query=query, body=body)

    def list_campaign_analytics_recipients(self, path=None, query=None, body=None):
        return self.call("listCampaignAnalyticsRecipients", path=path, query=query, body=body)

    def list_campaign_analytics_replies(self, path=None, query=None, body=None):
        return self.call("listCampaignAnalyticsReplies", path=path, query=query, body=body)

    def list_campaign_analytics_errors(self, path=None, query=None, body=None):
        return self.call("listCampaignAnalyticsErrors", path=path, query=query, body=body)

    def preview_campaign_segment(self, path=None, query=None, body=None):
        return self.call("previewCampaignSegment", path=path, query=query, body=body)

    def materialize_campaign_segment(self, path=None, query=None, body=None):
        return self.call("materializeCampaignSegment", path=path, query=query, body=body)

    def import_campaign_segment_from_rules(self, path=None, query=None, body=None):
        return self.call("importCampaignSegmentFromRules", path=path, query=query, body=body)

    def download_campaign_segment_members_template(self, path=None, query=None, body=None):
        return self.call("downloadCampaignSegmentMembersTemplate", path=path, query=query, body=body)

    def export_campaign_segment_members(self, path=None, query=None, body=None):
        return self.call("exportCampaignSegmentMembers", path=path, query=query, body=body)

    def import_campaign_segment_members(self, path=None, query=None, body=None):
        return self.call("importCampaignSegmentMembers", path=path, query=query, body=body)

    def list_campaign_stoplist(self, path=None, query=None, body=None):
        return self.call("listCampaignStoplist", path=path, query=query, body=body)

    def add_campaign_stoplist_entry(self, path=None, query=None, body=None):
        return self.call("addCampaignStoplistEntry", path=path, query=query, body=body)

    def remove_campaign_stoplist_entry(self, path=None, query=None, body=None):
        return self.call("removeCampaignStoplistEntry", path=path, query=query, body=body)

    def list_campaign_stoplist_keywords(self, path=None, query=None, body=None):
        return self.call("listCampaignStoplistKeywords", path=path, query=query, body=body)

    def add_campaign_stoplist_keyword(self, path=None, query=None, body=None):
        return self.call("addCampaignStoplistKeyword", path=path, query=query, body=body)

    def delete_campaign_stoplist_keyword(self, path=None, query=None, body=None):
        return self.call("deleteCampaignStoplistKeyword", path=path, query=query, body=body)

    def get_campaign_stoplist_settings(self, path=None, query=None, body=None):
        return self.call("getCampaignStoplistSettings", path=path, query=query, body=body)

    def update_campaign_stoplist_settings(self, path=None, query=None, body=None):
        return self.call("updateCampaignStoplistSettings", path=path, query=query, body=body)

    def download_campaign_cost_expenses(self, path=None, query=None, body=None):
        return self.call("downloadCampaignCostExpenses", path=path, query=query, body=body)

    def list_campaign_cost_expenses(self, path=None, query=None, body=None):
        return self.call("listCampaignCostExpenses", path=path, query=query, body=body)

    def forecast_campaign_cost(self, path=None, query=None, body=None):
        return self.call("forecastCampaignCost", path=path, query=query, body=body)

    def get_campaign_cost_actual(self, path=None, query=None, body=None):
        return self.call("getCampaignCostActual", path=path, query=query, body=body)

    def retry_failed_campaign(self, path=None, query=None, body=None):
        return self.call("retryFailedCampaign", path=path, query=query, body=body)

    def validate_campaign_variables(self, path=None, query=None, body=None):
        return self.call("validateCampaignVariables", path=path, query=query, body=body)

