# CreateSettingsRequestWebhookUrl

Replacement webhook URL, or array of URLs (max 5)

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------

## Example

```python
from one_msg_sdk.models.create_settings_request_webhook_url import CreateSettingsRequestWebhookUrl

# TODO update the JSON string below
json = "{}"
# create an instance of CreateSettingsRequestWebhookUrl from a JSON string
create_settings_request_webhook_url_instance = CreateSettingsRequestWebhookUrl.from_json(json)
# print the JSON string representation of the object
print(CreateSettingsRequestWebhookUrl.to_json())

# convert the object into a dict
create_settings_request_webhook_url_dict = create_settings_request_webhook_url_instance.to_dict()
# create an instance of CreateSettingsRequestWebhookUrl from a dict
create_settings_request_webhook_url_from_dict = CreateSettingsRequestWebhookUrl.from_dict(create_settings_request_webhook_url_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


