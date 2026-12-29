# SendMessageRequestDirectSend

Optional. Ignored unless `category` is `utility` or `authentication`. `serviceFirst` is not forwarded to Meta. 

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**service_first** | **bool** | When true, send a service message first. Success stops there. A closed-window error (131047) retries as Direct Send. Any other error is returned and Direct Send is not attempted. Omit or false to send Direct Send immediately, even inside an open window.  | [optional] 
**template_name** | **str** | Utility only. Meta creates or reuses a Direct Send template with this exact name (&#x60;^[a-z0-9_]+$&#x60;, max 512). Do not reuse a template created by hand.  | [optional] 

## Example

```python
from one_msg_sdk.models.send_message_request_direct_send import SendMessageRequestDirectSend

# TODO update the JSON string below
json = "{}"
# create an instance of SendMessageRequestDirectSend from a JSON string
send_message_request_direct_send_instance = SendMessageRequestDirectSend.from_json(json)
# print the JSON string representation of the object
print(SendMessageRequestDirectSend.to_json())

# convert the object into a dict
send_message_request_direct_send_dict = send_message_request_direct_send_instance.to_dict()
# create an instance of SendMessageRequestDirectSend from a dict
send_message_request_direct_send_from_dict = SendMessageRequestDirectSend.from_dict(send_message_request_direct_send_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


