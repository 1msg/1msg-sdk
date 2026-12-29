# CreateUploadMediaRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**body** | **str** | File HTTP(S) URL or base64 data URI (&#x60;data:&lt;mime&gt;;base64,...&#x60;) | [optional] 
**url** | **str** | Alias for &#x60;body&#x60; — public HTTP(S) URL of the file to upload | [optional] 

## Example

```python
from one_msg_sdk.models.create_upload_media_request import CreateUploadMediaRequest

# TODO update the JSON string below
json = "{}"
# create an instance of CreateUploadMediaRequest from a JSON string
create_upload_media_request_instance = CreateUploadMediaRequest.from_json(json)
# print the JSON string representation of the object
print(CreateUploadMediaRequest.to_json())

# convert the object into a dict
create_upload_media_request_dict = create_upload_media_request_instance.to_dict()
# create an instance of CreateUploadMediaRequest from a dict
create_upload_media_request_from_dict = CreateUploadMediaRequest.from_dict(create_upload_media_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


