# CreateGroupsRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**group_name** | **str** | Group subject / name | 
**description** | **str** | Optional group description | [optional] 

## Example

```python
from one_msg_sdk.models.create_groups_request import CreateGroupsRequest

# TODO update the JSON string below
json = "{}"
# create an instance of CreateGroupsRequest from a JSON string
create_groups_request_instance = CreateGroupsRequest.from_json(json)
# print the JSON string representation of the object
print(CreateGroupsRequest.to_json())

# convert the object into a dict
create_groups_request_dict = create_groups_request_instance.to_dict()
# create an instance of CreateGroupsRequest from a dict
create_groups_request_from_dict = CreateGroupsRequest.from_dict(create_groups_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


