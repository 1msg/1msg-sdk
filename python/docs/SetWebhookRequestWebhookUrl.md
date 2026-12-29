# SetWebhookRequestWebhookUrl

HTTP or HTTPS URL, or array of URLs (max 5). Replaces the stored list. Empty values are rejected — clear webhooks with `POST /settings`. 

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------

## Example

```python
from one_msg_sdk.models.set_webhook_request_webhook_url import SetWebhookRequestWebhookUrl

# TODO update the JSON string below
json = "{}"
# create an instance of SetWebhookRequestWebhookUrl from a JSON string
set_webhook_request_webhook_url_instance = SetWebhookRequestWebhookUrl.from_json(json)
# print the JSON string representation of the object
print(SetWebhookRequestWebhookUrl.to_json())

# convert the object into a dict
set_webhook_request_webhook_url_dict = set_webhook_request_webhook_url_instance.to_dict()
# create an instance of SetWebhookRequestWebhookUrl from a dict
set_webhook_request_webhook_url_from_dict = SetWebhookRequestWebhookUrl.from_dict(set_webhook_request_webhook_url_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


