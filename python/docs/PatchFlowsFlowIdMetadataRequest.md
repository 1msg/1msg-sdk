# PatchFlowsFlowIdMetadataRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **str** |  | [optional] 
**categories** | **List[str]** |  | [optional] 
**endpoint_uri** | **str** | HTTPS endpoint for the Flow data channel | [optional] 

## Example

```python
from one_msg_sdk.models.patch_flows_flow_id_metadata_request import PatchFlowsFlowIdMetadataRequest

# TODO update the JSON string below
json = "{}"
# create an instance of PatchFlowsFlowIdMetadataRequest from a JSON string
patch_flows_flow_id_metadata_request_instance = PatchFlowsFlowIdMetadataRequest.from_json(json)
# print the JSON string representation of the object
print(PatchFlowsFlowIdMetadataRequest.to_json())

# convert the object into a dict
patch_flows_flow_id_metadata_request_dict = patch_flows_flow_id_metadata_request_instance.to_dict()
# create an instance of PatchFlowsFlowIdMetadataRequest from a dict
patch_flows_flow_id_metadata_request_from_dict = PatchFlowsFlowIdMetadataRequest.from_dict(patch_flows_flow_id_metadata_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


