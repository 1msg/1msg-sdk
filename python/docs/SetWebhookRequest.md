# SetWebhookRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**webhook_url** | [**SetWebhookRequestWebhookUrl**](SetWebhookRequestWebhookUrl.md) |  | 

## Example

```python
from one_msg_sdk.models.set_webhook_request import SetWebhookRequest

# TODO update the JSON string below
json = "{}"
# create an instance of SetWebhookRequest from a JSON string
set_webhook_request_instance = SetWebhookRequest.from_json(json)
# print the JSON string representation of the object
print(SetWebhookRequest.to_json())

# convert the object into a dict
set_webhook_request_dict = set_webhook_request_instance.to_dict()
# create an instance of SetWebhookRequest from a dict
set_webhook_request_from_dict = SetWebhookRequest.from_dict(set_webhook_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


