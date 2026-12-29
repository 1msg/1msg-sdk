# GetWebhook200Response


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**webhook_url** | [**GetWebhook200ResponseWebhookUrl**](GetWebhook200ResponseWebhookUrl.md) |  | [optional] 
**have_disabled_webhooks** | **bool** | &#x60;true&#x60; when at least one URL in &#x60;webhookUrl&#x60; is sticky auto-disabled. Not \&quot;the channel is dead\&quot;: other configured URLs still receive events. Send/receive are unaffected.  | [optional] 
**circuit_state** | **str** | Compatibility scalar for **one** URL (first sticky-disabled, else first configured). Not the channel as a whole. Prefer &#x60;webhookStatuses[].circuitState&#x60;.  | [optional] 
**reason** | **str** | Last qualifying fail reason of the summary URL (same URL as &#x60;circuitState&#x60;) | [optional] 
**fails** | **int** | Diagnostic only (summary URL). Qualifying failures in the rolling ~10 minute breaker window — not lifetime and not customer retries. Prefer &#x60;webhookStatuses&#x60; / &#x60;disabledWebhooks&#x60;.  | [optional] 
**trips** | **int** | Diagnostic only (summary URL). Failed recovery probes (≈15 min → 1 h → 6 h). Sticky disable after 3. Not a blind unblock timer.  | [optional] 
**disabled_at** | **int** | Epoch milliseconds when the summary URL became sticky-disabled | [optional] 
**first_fail_at** | **int** | Diagnostic only (summary URL). Epoch ms of the first fail in the current ~10 minute window (pairs with &#x60;fails&#x60;).  | [optional] 
**last_status** | **int** | Last HTTP status from the summary URL, when known | [optional] 
**next_probe_at** | **int** | Epoch milliseconds of the next half-open probe for the summary URL, if any | [optional] 
**disabled_webhooks** | **List[Dict[str, object]]** | Currently configured URLs that are sticky auto-disabled (subset of &#x60;webhookUrl&#x60;). Does not include leftover URLs that are no longer configured.  | [optional] 
**webhook_statuses** | [**List[WebhookUrlStatus]**](WebhookUrlStatus.md) | One entry per currently configured URL. Prefer this over top-level &#x60;haveDisabledWebhooks&#x60; / &#x60;circuitState&#x60; when more than one webhook is set.  | [optional] 

## Example

```python
from one_msg_sdk.models.get_webhook200_response import GetWebhook200Response

# TODO update the JSON string below
json = "{}"
# create an instance of GetWebhook200Response from a JSON string
get_webhook200_response_instance = GetWebhook200Response.from_json(json)
# print the JSON string representation of the object
print(GetWebhook200Response.to_json())

# convert the object into a dict
get_webhook200_response_dict = get_webhook200_response_instance.to_dict()
# create an instance of GetWebhook200Response from a dict
get_webhook200_response_from_dict = GetWebhook200Response.from_dict(get_webhook200_response_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


