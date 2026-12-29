# GetStatus200Response


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**is_cloud** | **bool** |  | [optional] 
**status** | **str** | typically &#x60;connected&#x60; when the number can send | [optional] 
**account_status** | **str** |  | [optional] 
**mm_lite_available** | **bool** |  | [optional] 
**health_status_warning** | **str** | Optional soft-fail warning when Meta Graph health_status could not be loaded. Never includes internal provider names. | [optional] 

## Example

```python
from one_msg_sdk.models.get_status200_response import GetStatus200Response

# TODO update the JSON string below
json = "{}"
# create an instance of GetStatus200Response from a JSON string
get_status200_response_instance = GetStatus200Response.from_json(json)
# print the JSON string representation of the object
print(GetStatus200Response.to_json())

# convert the object into a dict
get_status200_response_dict = get_status200_response_instance.to_dict()
# create an instance of GetStatus200Response from a dict
get_status200_response_from_dict = GetStatus200Response.from_dict(get_status200_response_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


