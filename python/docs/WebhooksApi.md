# one_msg_sdk.WebhooksApi

All URIs are relative to *https://api.1msg.io*

Method | HTTP request | Description
------------- | ------------- | -------------
[**get_webhook**](WebhooksApi.md#get_webhook) | **GET** /webhook | Get webhook URL
[**set_webhook**](WebhooksApi.md#set_webhook) | **POST** /webhook | Set webhook URL


# **get_webhook**
> GetWebhook200Response get_webhook(token)

Get webhook URL

Return the webhook URL(s) currently configured for this channel, plus delivery
status for each URL.

`webhookUrl` is a string when a single URL is set, an array of strings when
multiple URLs are configured, or `null` if none is set.

**Prefer `webhookStatuses`.** The circuit breaker is per URL, not per channel.
If 1 of 4 URLs is sticky-disabled, that URL is skipped; the other three still
receive events. Send/receive are not affected.

Channel-level `haveDisabledWebhooks`, `circuitState`, `reason`, `fails`,
`trips`, and timestamps are a compatibility summary of **one** URL (the first
sticky-disabled URL, else the first configured URL). They are not "the channel
is dead".

- `haveDisabledWebhooks` — `true` when **at least one** URL in `webhookUrl` is
  sticky auto-disabled. Live URLs still get events.
- `circuitState` — compressed scalar for that same primary URL:
  `ok` | `degraded` | `open` | `half_open` | `disabled`.
- `disabledWebhooks` — currently configured URLs that are sticky-disabled
  (subset of `webhookUrl`).
- `webhookStatuses` — one row per currently configured URL. Use this array
  to see which endpoints are live vs skipped.
- `fails` / `trips` / `firstFailAt` — **diagnostics for support**, not product
  UI. `fails` = failures in a rolling ~10 minute window (not lifetime).
  `trips` = failed recovery probes on the 15 min → 1 h → 6 h schedule (sticky
  disable after 3). Clients can ignore these and use `webhookStatuses` +
  `disabledWebhooks` only.

Sticky disable skips delivery; it does not unconfigure the URL (it stays in
`webhookUrl`). Re-enable with `POST /webhook` or `POST /settings`. Those
endpoints **replace** the whole list — with multiple URLs, send the full array.


### Example

* Api Key Authentication (tokenAuth):

```python
import one_msg_sdk
from one_msg_sdk.models.get_webhook200_response import GetWebhook200Response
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
    api_instance = one_msg_sdk.WebhooksApi(api_client)
    token = 'token_example' # str | JWT token or API key for authorization

    try:
        # Get webhook URL
        api_response = api_instance.get_webhook(token)
        print("The response of WebhooksApi->get_webhook:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling WebhooksApi->get_webhook: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **str**| JWT token or API key for authorization | 

### Return type

[**GetWebhook200Response**](GetWebhook200Response.md)

### Authorization

[tokenAuth](../README.md#tokenAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Current webhook URL and per-URL circuit status |  -  |
**401** | Invalid or missing authentication token |  -  |
**500** | Internal server error |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **set_webhook**
> SetWebhook200Response set_webhook(token, set_webhook_request)

Set webhook URL

Set the client webhook URL that receives inbound events for this channel.

**Replaces** the stored webhook list (it does not append). To deliver the same
events to several endpoints, pass an array in `webhookUrl` (max 5) or use
`POST /settings`. With several URLs already configured, posting only the
disabled URL **drops the others** — send the complete array to re-enable one
of many.

Incoming payloads include messages, delivery ACKs, group updates, coexistence
echoes, and calling events. WhatsApp Calling payloads (`type: "calls"`) are
documented under the **Calling** tag. Call permission replies arrive on the
normal messages path (`call_permission_reply`).

Repeating `POST /webhook` with the same URL(s) clears an auto-disable (self-serve
re-enable). Send/receive are not affected by webhook auto-disable.


### Example

* Api Key Authentication (tokenAuth):

```python
import one_msg_sdk
from one_msg_sdk.models.set_webhook200_response import SetWebhook200Response
from one_msg_sdk.models.set_webhook_request import SetWebhookRequest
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
    api_instance = one_msg_sdk.WebhooksApi(api_client)
    token = 'token_example' # str | JWT token or API key for authorization
    set_webhook_request = {"webhookUrl":"https://example.com/webhook"} # SetWebhookRequest | 

    try:
        # Set webhook URL
        api_response = api_instance.set_webhook(token, set_webhook_request)
        print("The response of WebhooksApi->set_webhook:\n")
        pprint(api_response)
    except Exception as e:
        print("Exception when calling WebhooksApi->set_webhook: %s\n" % e)
```



### Parameters


Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **token** | **str**| JWT token or API key for authorization | 
 **set_webhook_request** | [**SetWebhookRequest**](SetWebhookRequest.md)|  | 

### Return type

[**SetWebhook200Response**](SetWebhook200Response.md)

### Authorization

[tokenAuth](../README.md#tokenAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details

| Status code | Description | Response headers |
|-------------|-------------|------------------|
**200** | Webhook configured |  -  |
**401** | Invalid or missing authentication token |  -  |
**500** | Internal server error |  -  |

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

