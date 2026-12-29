# SendReactionRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**phone** | **str** | Recipient phone with country code. Use phone or chatId. | [optional] 
**chat_id** | **str** | Recipient chat ID (&#x60;phone@c.us&#x60;, group &#x60;@g.us&#x60;, or BSUID &#x60;@lid&#x60;). Use phone or chatId. | [optional] 
**body** | **str** |  | [optional] 
**quoted_msg_id** | **str** |  | [optional] 

## Example

```python
from one_msg_sdk.models.send_reaction_request import SendReactionRequest

# TODO update the JSON string below
json = "{}"
# create an instance of SendReactionRequest from a JSON string
send_reaction_request_instance = SendReactionRequest.from_json(json)
# print the JSON string representation of the object
print(SendReactionRequest.to_json())

# convert the object into a dict
send_reaction_request_dict = send_reaction_request_instance.to_dict()
# create an instance of SendReactionRequest from a dict
send_reaction_request_from_dict = SendReactionRequest.from_dict(send_reaction_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


