# CreateFlowsRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**name** | **str** | Flow name | 
**categories** | **List[str]** | One or more Flow categories | 
**endpoint_uri** | **str** | HTTPS endpoint for the Flow data channel | [optional] 
**publish** | **bool** | Publish immediately after create | [optional] 
**flow_json** | **Dict[str, object]** | Optional Flow JSON document | [optional] 

## Example

```python
from one_msg_sdk.models.create_flows_request import CreateFlowsRequest

# TODO update the JSON string below
json = "{}"
# create an instance of CreateFlowsRequest from a JSON string
create_flows_request_instance = CreateFlowsRequest.from_json(json)
# print the JSON string representation of the object
print(CreateFlowsRequest.to_json())

# convert the object into a dict
create_flows_request_dict = create_flows_request_instance.to_dict()
# create an instance of CreateFlowsRequest from a dict
create_flows_request_from_dict = CreateFlowsRequest.from_dict(create_flows_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


