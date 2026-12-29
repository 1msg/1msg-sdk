# PatchFlowsFlowIdAssetsRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**flow_json** | **Dict[str, object]** | WhatsApp Flow JSON document | 

## Example

```python
from one_msg_sdk.models.patch_flows_flow_id_assets_request import PatchFlowsFlowIdAssetsRequest

# TODO update the JSON string below
json = "{}"
# create an instance of PatchFlowsFlowIdAssetsRequest from a JSON string
patch_flows_flow_id_assets_request_instance = PatchFlowsFlowIdAssetsRequest.from_json(json)
# print the JSON string representation of the object
print(PatchFlowsFlowIdAssetsRequest.to_json())

# convert the object into a dict
patch_flows_flow_id_assets_request_dict = patch_flows_flow_id_assets_request_instance.to_dict()
# create an instance of PatchFlowsFlowIdAssetsRequest from a dict
patch_flows_flow_id_assets_request_from_dict = PatchFlowsFlowIdAssetsRequest.from_dict(patch_flows_flow_id_assets_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


