# CreateSettingsRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**webhook_url** | [**CreateSettingsRequestWebhookUrl**](CreateSettingsRequestWebhookUrl.md) |  | [optional] 
**guaranteed_hooks** | **bool** |  | [optional] 
**ack_notifications_on** | **bool** |  | [optional] 
**raw_hooks** | **bool** |  | [optional] 
**template_analytics_enabled** | **bool** |  | [optional] 
**cta_url_link_tracking_opted_out** | **bool** |  | [optional] 

## Example

```python
from one_msg_sdk.models.create_settings_request import CreateSettingsRequest

# TODO update the JSON string below
json = "{}"
# create an instance of CreateSettingsRequest from a JSON string
create_settings_request_instance = CreateSettingsRequest.from_json(json)
# print the JSON string representation of the object
print(CreateSettingsRequest.to_json())

# convert the object into a dict
create_settings_request_dict = create_settings_request_instance.to_dict()
# create an instance of CreateSettingsRequest from a dict
create_settings_request_from_dict = CreateSettingsRequest.from_dict(create_settings_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


