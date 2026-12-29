# SendContactRequestContactsInnerPhonesInner


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**phone** | **str** | E.164 phone (&#x60;+79181976551&#x60;). Not a timestamp. | [optional] 
**type** | **str** |  | [optional] 
**wa_id** | **str** |  | [optional] 

## Example

```python
from one_msg_sdk.models.send_contact_request_contacts_inner_phones_inner import SendContactRequestContactsInnerPhonesInner

# TODO update the JSON string below
json = "{}"
# create an instance of SendContactRequestContactsInnerPhonesInner from a JSON string
send_contact_request_contacts_inner_phones_inner_instance = SendContactRequestContactsInnerPhonesInner.from_json(json)
# print the JSON string representation of the object
print(SendContactRequestContactsInnerPhonesInner.to_json())

# convert the object into a dict
send_contact_request_contacts_inner_phones_inner_dict = send_contact_request_contacts_inner_phones_inner_instance.to_dict()
# create an instance of SendContactRequestContactsInnerPhonesInner from a dict
send_contact_request_contacts_inner_phones_inner_from_dict = SendContactRequestContactsInnerPhonesInner.from_dict(send_contact_request_contacts_inner_phones_inner_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


