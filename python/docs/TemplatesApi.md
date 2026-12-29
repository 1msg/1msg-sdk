# one_msg_sdk.TemplatesApi

All URIs are relative to *https://api.1msg.io*

Method | HTTP request | Description
------------- | ------------- | -------------
[**add_template**](TemplatesApi.md#add_template) | **POST** /addTemplate | Create message template
[**list_templates**](TemplatesApi.md#list_templates) | **GET** /templates | Get templates list
[**remove_template**](TemplatesApi.md#remove_template) | **POST** /removeTemplate | Remove message template
[**send_template**](TemplatesApi.md#send_template) | **POST** /sendTemplate | Send Template Message


# **add_template**
> AddTemplate200Response add_template(token, add_template_request=add_template_request)

Create message template

Create a WABA message template (`name`, `category`, `language`, `components`).
After create, Meta reviews the template; list it with `GET /templates`.

Authentication OTP templates (`category: AUTHENTICATION`, copy-code / OTP
button) can later be sent only to a phone number. Meta does not accept a
BSUID recipient for them (error 131062). If the recipient is known only by
BSUID — for example they use a username and their phone number is not in
your Business Portfolio — that template cannot be sent.

To ask a BSUID user for their phone number, add a `REQUEST_CONTACT_INFO`
button on a `UTILITY` or `MARKETING` template. Do not send `text` on that
button — WhatsApp sets the label (and rejects a custom one). The button
also has no send-time parameters: `POST /sendTemplate` does not take a
button component for it. Inside an open 24-hour window, call
`POST /sendContactInfo` instead of a template.

When the user shares the number, the inbound webhook is a `contacts`
message with `origin: contact_request`. The phone is stored on that BSUID
automatically. See `POST /sendContactInfo`.

```json
{
  "name": "request_phone",
  "category": "UTILITY",
  "language": "en_US",
  "components": [
    {
      "type": "BODY",
      "text": "Please share your phone number so we can continue."
    },
    {
      "type": "BUTTONS",
      "buttons": [{ "type": "REQUEST_CONTACT_INFO" }]
    }
  ]
}
```


### Example

* Api Key Authentication (tokenAuth):

```python
import one_msg_sdk
from one_msg_sdk.models.add_template200_response import AddTemplate200Response
from one_msg_sdk.models.add_template_request import AddTemplateRequest
from one_msg_sdk.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://api.1msg.io
# See configuration.py for a list of all supported configuration parameters.
configuration = one_msg_sdk.Configuration(
    host = "https://api.1msg.io"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure API key authorization: tokenAuth
configuration.api_key['tokenAuth'] = os.environ["API_KEY"]

# Uncomment below to setup prefix (e.g. Bearer) for API key, if needed
# configuration.api_key_prefix['tokenAuth'] = 'Bearer'

# Enter a context with an instance of the API client
with one_msg_sdk.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = one_msg_sdk.TemplatesApi(api_client)
    token = 'token_example' # str | JWT token or API key for authorization
    add_template_request = {"name":"hello_world","category":"UTILITY","language":"en_US","components":[{"type":"BODY","text":"Hello {{1}}"}]} # AddTemplateRequest |  (optional)

    try:
        # Create message template
        api_response = api_instance.add_template(token, add_template_request=add_template_request)
        print("The response of TemplatesApi->add_template:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling TemplatesApi->add_template: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **str**| JWT token or API key for authorization | 
 **add_template_request** | [**AddTemplateRequest**](AddTemplateRequest.md)|  | [optional] 

### Return type

[**AddTemplate200Response**](AddTemplate200Response.md)

### Authorization

[tokenAuth](../README.md#tokenAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Template created. Provider payload is wrapped in &#x60;response&#x60;. |  -  |
**401** | Invalid or missing authentication token |  -  |
**500** | Internal server error |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **list_templates**
> ListTemplates200Response list_templates(token, limit=limit, offset=offset, sort=sort)

Get templates list

List message templates. Paginate with `limit` / `offset`; sort by `id`, `name`, or `status`.

### Example

* Api Key Authentication (tokenAuth):

```python
import one_msg_sdk
from one_msg_sdk.models.list_templates200_response import ListTemplates200Response
from one_msg_sdk.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://api.1msg.io
# See configuration.py for a list of all supported configuration parameters.
configuration = one_msg_sdk.Configuration(
    host = "https://api.1msg.io"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure API key authorization: tokenAuth
configuration.api_key['tokenAuth'] = os.environ["API_KEY"]

# Uncomment below to setup prefix (e.g. Bearer) for API key, if needed
# configuration.api_key_prefix['tokenAuth'] = 'Bearer'

# Enter a context with an instance of the API client
with one_msg_sdk.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = one_msg_sdk.TemplatesApi(api_client)
    token = 'token_example' # str | JWT token or API key for authorization
    limit = 56 # int |  (optional)
    offset = 56 # int |  (optional)
    sort = 'sort_example' # str | Sort field (`id`, `name`, or `status`) (optional)

    try:
        # Get templates list
        api_response = api_instance.list_templates(token, limit=limit, offset=offset, sort=sort)
        print("The response of TemplatesApi->list_templates:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling TemplatesApi->list_templates: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **str**| JWT token or API key for authorization | 
 **limit** | **int**|  | [optional] 
 **offset** | **int**|  | [optional] 
 **sort** | **str**| Sort field (&#x60;id&#x60;, &#x60;name&#x60;, or &#x60;status&#x60;) | [optional] 

### Return type

[**ListTemplates200Response**](ListTemplates200Response.md)

### Authorization

[tokenAuth](../README.md#tokenAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **remove_template**
> Dict[str, object] remove_template(token, remove_template_request)

Remove message template

Delete a message template by `name` (all language versions of that name).

### Example

* Api Key Authentication (tokenAuth):

```python
import one_msg_sdk
from one_msg_sdk.models.remove_template_request import RemoveTemplateRequest
from one_msg_sdk.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://api.1msg.io
# See configuration.py for a list of all supported configuration parameters.
configuration = one_msg_sdk.Configuration(
    host = "https://api.1msg.io"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure API key authorization: tokenAuth
configuration.api_key['tokenAuth'] = os.environ["API_KEY"]

# Uncomment below to setup prefix (e.g. Bearer) for API key, if needed
# configuration.api_key_prefix['tokenAuth'] = 'Bearer'

# Enter a context with an instance of the API client
with one_msg_sdk.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = one_msg_sdk.TemplatesApi(api_client)
    token = 'token_example' # str | JWT token or API key for authorization
    remove_template_request = {"name":"hello_world"} # RemoveTemplateRequest | 

    try:
        # Remove message template
        api_response = api_instance.remove_template(token, remove_template_request)
        print("The response of TemplatesApi->remove_template:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling TemplatesApi->remove_template: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **str**| JWT token or API key for authorization | 
 **remove_template_request** | [**RemoveTemplateRequest**](RemoveTemplateRequest.md)|  | 

### Return type

**Dict[str, object]**

### Authorization

[tokenAuth](../README.md#tokenAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Template removed |  -  |
**401** | Invalid or missing authentication token |  -  |
**500** | Internal server error |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **send_template**
> Dict[str, object] send_template(token, send_template_request=send_template_request)

Send Template Message

Send a WhatsApp **template** message (works outside the 24-hour session window).

Use this tool — not `send_message` — when the 24h session is closed.

`params` MUST be Cloud API **component objects**, never a flat list of strings
and never the old On-Prem `hsm` / `localizable_params` format.

Example body variable `{{1}}`:

```json
{
  "type": "body",
  "parameters": [{ "type": "text", "text": "Ivan" }]
}
```

Do not send `"type": "hsm"` and do not send `params: ["Ivan", "123"]`.

Supported `params` button `sub_type` values include: `url`, `quick_reply`,
`copy_code` / `coupon_code`, `catalog`, `flow`, `limited_time_offer`, and
**`order_details`** (WhatsApp Payments **India only** — requires an approved
Utility template with an ORDER_DETAILS button).

Convenience wrapper with structured fields: `POST /sendOrderDetails`.

Authentication OTP templates (category `AUTHENTICATION`, or a template with
an OTP / copy-code button) can only be sent to a phone number (`phone` or a
phone `chatId`). Meta rejects a BSUID `recipient` for these templates with
error 131062. If the recipient is known only by BSUID — for example they
use a username and their phone number is not in your Business Portfolio —
the template cannot be sent.

A `REQUEST_CONTACT_INFO` button (UTILITY or MARKETING only) has no
send-time parameters. Do not add a button component for it in `params`,
and do not send button text — WhatsApp sets that label on the template.
Create the button with `POST /addTemplate` as
`{ "type": "REQUEST_CONTACT_INFO" }` with no `text`. Inside an open 24-hour
window, `POST /sendContactInfo` asks for the number without a template.


### Example

* Api Key Authentication (tokenAuth):

```python
import one_msg_sdk
from one_msg_sdk.models.send_template_request import SendTemplateRequest
from one_msg_sdk.rest import ApiException
from pprint import pprint

# Defining the host is optional and defaults to https://api.1msg.io
# See configuration.py for a list of all supported configuration parameters.
configuration = one_msg_sdk.Configuration(
    host = "https://api.1msg.io"
)

# The client must configure the authentication and authorization parameters
# in accordance with the API server security policy.
# Examples for each auth method are provided below, use the example that
# satisfies your auth use case.

# Configure API key authorization: tokenAuth
configuration.api_key['tokenAuth'] = os.environ["API_KEY"]

# Uncomment below to setup prefix (e.g. Bearer) for API key, if needed
# configuration.api_key_prefix['tokenAuth'] = 'Bearer'

# Enter a context with an instance of the API client
with one_msg_sdk.ApiClient(configuration) as api_client:
    # Create an instance of the API class
    api_instance = one_msg_sdk.TemplatesApi(api_client)
    token = 'token_example' # str | JWT token or API key for authorization
    send_template_request = {"template":"test_buttons_2","language":{"policy":"deterministic","code":"ru"},"namespace":"41123797_e45e_4f06_a2fa_443b27c6f5ec","phone":"{{testPhone}}","params":[{"type":"body","parameters":[{"type":"text","text":"Ivan"}]}]} # SendTemplateRequest |  (optional)

    try:
        # Send Template Message
        api_response = api_instance.send_template(token, send_template_request=send_template_request)
        print("The response of TemplatesApi->send_template:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling TemplatesApi->send_template: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **str**| JWT token or API key for authorization | 
 **send_template_request** | [**SendTemplateRequest**](SendTemplateRequest.md)|  | [optional] 

### Return type

**Dict[str, object]**

### Authorization

[tokenAuth](../README.md#tokenAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | OK |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

