# CombinedStatus

## Properties
Name | Type | Description | Notes
------------ | ------------- | ------------- | -------------
**commitUrl** | **String** |  |  [optional]
**repository** | [**Repository**](Repository.md) |  |  [optional]
**sha** | **String** |  |  [optional]
**state** | [**StateEnum**](#StateEnum) |  |  [optional]
**statuses** | [**List&lt;CommitStatus&gt;**](CommitStatus.md) |  |  [optional]
**totalCount** | **Long** |  |  [optional]
**url** | **String** |  |  [optional]

<a name="StateEnum"></a>
## Enum: StateEnum
Name | Value
---- | -----
PENDING | &quot;pending&quot;
SUCCESS | &quot;success&quot;
ERROR | &quot;error&quot;
FAILURE | &quot;failure&quot;
WARNING | &quot;warning&quot;
SKIPPED | &quot;skipped&quot;
