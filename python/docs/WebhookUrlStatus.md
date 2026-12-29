# WebhookUrlStatus

Circuit / auto-disable status for one configured webhook URL. The breaker is per URL (`instanceId` + URL hash), not per channel. 

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**url** | **str** | This webhook URL (same string as in &#x60;webhookUrl&#x60;) | 
**circuit_state** | **str** | Delivery state for this URL only. &#x60;ok&#x60; delivering; &#x60;degraded&#x60; recent qualifying fails (still delivering, warning email on the 2nd fail); &#x60;open&#x60; skipping most deliveries pending a probe; &#x60;half_open&#x60; probe in flight (resume only on HTTP 2xx); &#x60;disabled&#x60; sticky auto-disabled until self-serve re-enable (&#x60;POST /webhook&#x60; / &#x60;POST /settings&#x60; with this URL) or a successful probe before sticky disable.  | 
**reason** | **str** | Last qualifying fail reason, e.g. &#x60;http_404&#x60; or &#x60;timeout_or_network&#x60; | [optional] 
**fails** | **int** | Diagnostic only — safe for clients to ignore. Number of qualifying delivery failures in the rolling ~10 minute breaker window (not lifetime, not \&quot;how many times the customer retried\&quot;). Prefer &#x60;circuitState&#x60; / &#x60;disabledWebhooks&#x60;.  | [optional] 
**trips** | **int** | Diagnostic only — safe for clients to ignore. How many recovery probes already failed for this URL. Probes run on a schedule (≈15 min → 1 h → 6 h); sticky disable after 3 failed probes. The 6 h step is the last probe, not a blind \&quot;unblock in 6 hours\&quot; timer.  | [optional] 
**disabled_at** | **int** | Epoch milliseconds when this URL became sticky-disabled | [optional] 
**first_fail_at** | **int** | Diagnostic only. Epoch ms of the first fail in the current ~10 minute window (pairs with &#x60;fails&#x60;; not a customer-facing period).  | [optional] 
**last_status** | **int** | Last HTTP status from this URL, when known | [optional] 
**next_probe_at** | **int** | Epoch milliseconds of the next half-open probe, if any | [optional] 

## Example

```python
from one_msg_sdk.models.webhook_url_status import WebhookUrlStatus

# TODO update the JSON string below
json = "{}"
# create an instance of WebhookUrlStatus from a JSON string
webhook_url_status_instance = WebhookUrlStatus.from_json(json)
# print the JSON string representation of the object
print(WebhookUrlStatus.to_json())

# convert the object into a dict
webhook_url_status_dict = webhook_url_status_instance.to_dict()
# create an instance of WebhookUrlStatus from a dict
webhook_url_status_from_dict = WebhookUrlStatus.from_dict(webhook_url_status_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


