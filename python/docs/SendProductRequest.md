# SendProductRequest


## Properties

Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**phone** | **str** | Recipient phone with country code. Use phone or chatId. | [optional] 
**chat_id** | **str** | Recipient chat ID (&#x60;phone@c.us&#x60;, group &#x60;@g.us&#x60;, or BSUID &#x60;@lid&#x60;). Use phone or chatId. | [optional] 
**quoted_msg_id** | **str** |  | [optional] 
**body** | **str** | Optional message text shown with the product | [optional] 
**footer** | **str** |  | [optional] 
**header** | **str** | Text header (product list only) | [optional] 
**action** | **Dict[str, object]** | Catalog action (&#x60;catalog_id&#x60; + &#x60;product_retailer_id&#x60;, or &#x60;sections&#x60; for a list) | 

## Example

```python
from one_msg_sdk.models.send_product_request import SendProductRequest

# TODO update the JSON string below
json = "{}"
# create an instance of SendProductRequest from a JSON string
send_product_request_instance = SendProductRequest.from_json(json)
# print the JSON string representation of the object
print(SendProductRequest.to_json())

# convert the object into a dict
send_product_request_dict = send_product_request_instance.to_dict()
# create an instance of SendProductRequest from a dict
send_product_request_from_dict = SendProductRequest.from_dict(send_product_request_dict)
```
[[Back to Model list]](../README.md#documentation-for-models) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to README]](../README.md)


