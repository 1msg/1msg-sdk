# SendContactInfoRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**phone** | **str** | Recipient phone with country code. Use phone, chatId, or bsuid. | [optional] 
**chat_id** | **str** | Recipient chat ID (&#x60;phone@c.us&#x60;, BSUID &#x60;@lid&#x60;, or username &#x60;@username&#x60;). | [optional] 
**bsuid** | **str** | Business-scoped user id, for example &#x60;US.13491208655302741918&#x60;. | [optional] 
**quoted_msg_id** | **str** |  | [optional] 
**body** | **str** | Text shown above the share-contact button. WhatsApp sets the button label; do not send button text.  | 

## Example

```python
from one_msg_sdk.models.send_contact_info_request import SendContactInfoRequest

# TODO update the JSON string below
json = "{}"
# create an instance of SendContactInfoRequest from a JSON string
send_contact_info_request_instance = SendContactInfoRequest.from_json(json)
# print the JSON string representation of the object
print(SendContactInfoRequest.to_json())

# convert the object into a dict
send_contact_info_request_dict = send_contact_info_request_instance.to_dict()
# create an instance of SendContactInfoRequest from a dict
send_contact_info_request_from_dict = SendContactInfoRequest.from_dict(send_contact_info_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


