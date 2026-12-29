# SendContactRequestContact

Simple contact card. Use this or `contacts`.

## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | [**SendContactRequestContactName**](SendContactRequestContactName.md) |  | 
**phone** | **str** | Contact phone in E.164 (&#x60;+79181976551&#x60;), not a timestamp | 
**email** | **str** |  | [optional] 
**org** | **Dict[str, object]** |  | [optional] 
**url** | **str** |  | [optional] 

## Example

```python
from one_msg_sdk.models.send_contact_request_contact import SendContactRequestContact

# TODO update the JSON string below
json = "{}"
# create an instance of SendContactRequestContact from a JSON string
send_contact_request_contact_instance = SendContactRequestContact.from_json(json)
# print the JSON string representation of the object
print(SendContactRequestContact.to_json())

# convert the object into a dict
send_contact_request_contact_dict = send_contact_request_contact_instance.to_dict()
# create an instance of SendContactRequestContact from a dict
send_contact_request_contact_from_dict = SendContactRequestContact.from_dict(send_contact_request_contact_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


