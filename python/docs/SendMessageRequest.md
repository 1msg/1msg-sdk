# SendMessageRequest

Request body for sending a text message

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**body** | **str** | Message text, UTF-8 or UTF-16 string with emoji | 
**quoted_msg_id** | **str** | Message ID to quote/reply to (Cloud API wamid) | [optional] 
**chat_id** | **str** | Recipient chat ID: phone@c.us, group@g.us, or BSUID@lid | [optional] 
**phone** | **int** | Phone number starting with country code (alternative to chatId) | [optional] 
**category** | **str** | Optional Direct Send category. Direct Send is in beta: Meta has not enabled it on every business portfolio. &#x60;utility&#x60; or &#x60;authentication&#x60; enables it. &#x60;authentication&#x60; is part of that beta and is not recommended. Omit or &#x60;service&#x60; keeps a normal service message (and the marketing auto-template outside the 24-hour window). &#x60;marketing&#x60; is rejected.  | [optional] 
**direct_send** | [**SendMessageRequestDirectSend**](SendMessageRequestDirectSend.md) |  | [optional] 

## Example

```python
from one_msg_sdk.models.send_message_request import SendMessageRequest

# TODO update the JSON string below
json = "{}"
# create an instance of SendMessageRequest from a JSON string
send_message_request_instance = SendMessageRequest.from_json(json)
# print the JSON string representation of the object
print(SendMessageRequest.to_json())

# convert the object into a dict
send_message_request_dict = send_message_request_instance.to_dict()
# create an instance of SendMessageRequest from a dict
send_message_request_from_dict = SendMessageRequest.from_dict(send_message_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


