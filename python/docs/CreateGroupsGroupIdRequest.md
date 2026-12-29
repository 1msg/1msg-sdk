# CreateGroupsGroupIdRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**subject** | **str** | New group subject / name | [optional] 
**description** | **str** | New group description | [optional] 
**profile_picture_file** | **str** | Image URL or base64 data URI for the group profile picture | [optional] 

## Example

```python
from one_msg_sdk.models.create_groups_group_id_request import CreateGroupsGroupIdRequest

# TODO update the JSON string below
json = "{}"
# create an instance of CreateGroupsGroupIdRequest from a JSON string
create_groups_group_id_request_instance = CreateGroupsGroupIdRequest.from_json(json)
# print the JSON string representation of the object
print(CreateGroupsGroupIdRequest.to_json())

# convert the object into a dict
create_groups_group_id_request_dict = create_groups_group_id_request_instance.to_dict()
# create an instance of CreateGroupsGroupIdRequest from a dict
create_groups_group_id_request_from_dict = CreateGroupsGroupIdRequest.from_dict(create_groups_group_id_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


