# SendButtonRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**phone** | **str** | Recipient phone with country code. Use phone or chatId. | [optional] 
**chat_id** | **str** | Recipient chat ID (&#x60;phone@c.us&#x60;, group &#x60;@g.us&#x60;, or BSUID &#x60;@lid&#x60;). Use phone or chatId. | [optional] 
**quoted_msg_id** | **str** | Optional Cloud API wamid to quote | [optional] 
**body** | **str** |  | [optional] 
**footer** | **str** |  | [optional] 
**header** | **Dict[str, object]** | Optional interactive header (text/image/video/document) | [optional] 
**buttons** | **List[object]** | Legacy alias for sections (&#x60;[{id,title}]&#x60;) | [optional] 
**sections** | [**List[SendButtonRequestSectionsInner]**](SendButtonRequestSectionsInner.md) |  | [optional] 

## Example

```python
from one_msg_sdk.models.send_button_request import SendButtonRequest

# TODO update the JSON string below
json = "{}"
# create an instance of SendButtonRequest from a JSON string
send_button_request_instance = SendButtonRequest.from_json(json)
# print the JSON string representation of the object
print(SendButtonRequest.to_json())

# convert the object into a dict
send_button_request_dict = send_button_request_instance.to_dict()
# create an instance of SendButtonRequest from a dict
send_button_request_from_dict = SendButtonRequest.from_dict(send_button_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


