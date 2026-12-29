# SetWebhook200Response


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**set** | **bool** | True when the stored webhook URL(s) match the request | [optional] 
**webhook_url** | [**SetWebhook200ResponseWebhookUrl**](SetWebhook200ResponseWebhookUrl.md) |  | [optional] 

## Example

```python
from one_msg_sdk.models.set_webhook200_response import SetWebhook200Response

# TODO update the JSON string below
json = "{}"
# create an instance of SetWebhook200Response from a JSON string
set_webhook200_response_instance = SetWebhook200Response.from_json(json)
# print the JSON string representation of the object
print(SetWebhook200Response.to_json())

# convert the object into a dict
set_webhook200_response_dict = set_webhook200_response_instance.to_dict()
# create an instance of SetWebhook200Response from a dict
set_webhook200_response_from_dict = SetWebhook200Response.from_dict(set_webhook200_response_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


