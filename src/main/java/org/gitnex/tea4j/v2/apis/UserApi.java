package org.gitnex.tea4j.v2.apis;

import java.util.Date;
import java.util.List;
import org.gitnex.tea4j.v2.CollectionFormats.*;
import org.gitnex.tea4j.v2.models.AccessToken;
import org.gitnex.tea4j.v2.models.ActionVariable;
import org.gitnex.tea4j.v2.models.ActionWorkflowJobsResponse;
import org.gitnex.tea4j.v2.models.ActionWorkflowRunsResponse;
import org.gitnex.tea4j.v2.models.Activity;
import org.gitnex.tea4j.v2.models.CreateAccessTokenOption;
import org.gitnex.tea4j.v2.models.CreateEmailOption;
import org.gitnex.tea4j.v2.models.CreateGPGKeyOption;
import org.gitnex.tea4j.v2.models.CreateHookOption;
import org.gitnex.tea4j.v2.models.CreateKeyOption;
import org.gitnex.tea4j.v2.models.CreateOAuth2ApplicationOptions;
import org.gitnex.tea4j.v2.models.CreateOrUpdateSecretOption;
import org.gitnex.tea4j.v2.models.CreateRepoOption;
import org.gitnex.tea4j.v2.models.CreateVariableOption;
import org.gitnex.tea4j.v2.models.DeleteEmailOption;
import org.gitnex.tea4j.v2.models.EditActionRunnerOption;
import org.gitnex.tea4j.v2.models.EditHookOption;
import org.gitnex.tea4j.v2.models.Email;
import org.gitnex.tea4j.v2.models.GPGKey;
import org.gitnex.tea4j.v2.models.Hook;
import org.gitnex.tea4j.v2.models.InlineResponse2001;
import org.gitnex.tea4j.v2.models.OAuth2Application;
import org.gitnex.tea4j.v2.models.PublicKey;
import org.gitnex.tea4j.v2.models.Repository;
import org.gitnex.tea4j.v2.models.StopWatch;
import org.gitnex.tea4j.v2.models.Team;
import org.gitnex.tea4j.v2.models.TrackedTime;
import org.gitnex.tea4j.v2.models.UpdateUserAvatarOption;
import org.gitnex.tea4j.v2.models.UpdateVariableOption;
import org.gitnex.tea4j.v2.models.User;
import org.gitnex.tea4j.v2.models.UserHeatmapData;
import org.gitnex.tea4j.v2.models.UserSettings;
import org.gitnex.tea4j.v2.models.UserSettingsOptions;
import retrofit2.Call;
import retrofit2.http.*;

public interface UserApi {
  /**
   * Create a repository
   *
   * @param body (optional)
   * @return Call&lt;Repository&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/repos")
  Call<Repository> createCurrentUserRepo(@retrofit2.http.Body CreateRepoOption body);

  /**
   * Create a user-level variable
   *
   * @param variablename name of the variable (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/actions/variables/{variablename}")
  Call<Void> createUserVariable(
      @retrofit2.http.Path("variablename") String variablename,
      @retrofit2.http.Body CreateVariableOption body);

  /**
   * Delete a user-level runner
   *
   * @param runnerId id of the runner (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/actions/runners/{runner_id}")
  Call<Void> deleteUserRunner(@retrofit2.http.Path("runner_id") String runnerId);

  /**
   * Delete a secret in a user scope
   *
   * @param secretname name of the secret (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/actions/secrets/{secretname}")
  Call<Void> deleteUserSecret(@retrofit2.http.Path("secretname") String secretname);

  /**
   * Delete a user-level variable which is created by current doer
   *
   * @param variablename name of the variable (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/actions/variables/{variablename}")
  Call<Void> deleteUserVariable(@retrofit2.http.Path("variablename") String variablename);

  /**
   * Get a user-level runner
   *
   * @param runnerId id of the runner (required)
   * @return Call&lt;Void&gt;
   */
  @GET("user/actions/runners/{runner_id}")
  Call<Void> getUserRunner(@retrofit2.http.Path("runner_id") String runnerId);

  /**
   * Get user-level runners
   *
   * @param disabled filter by disabled status (true or false) (optional)
   * @return Call&lt;Void&gt;
   */
  @GET("user/actions/runners")
  Call<Void> getUserRunners(@retrofit2.http.Query("disabled") Boolean disabled);

  /**
   * Get user settings
   *
   * @return Call&lt;List&lt;UserSettings&gt;&gt;
   */
  @GET("user/settings")
  Call<List<UserSettings>> getUserSettings();

  /**
   * Get a user-level variable which is created by current doer
   *
   * @param variablename name of the variable (required)
   * @return Call&lt;ActionVariable&gt;
   */
  @GET("user/actions/variables/{variablename}")
  Call<ActionVariable> getUserVariable(@retrofit2.http.Path("variablename") String variablename);

  /**
   * Get the user-level list of variables which is created by current doer
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;ActionVariable&gt;&gt;
   */
  @GET("user/actions/variables")
  Call<List<ActionVariable>> getUserVariablesList(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * Get workflow jobs
   *
   * @param status workflow status (pending, queued, in_progress, failure, success, skipped)
   *     (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;ActionWorkflowJobsResponse&gt;
   */
  @GET("user/actions/jobs")
  Call<ActionWorkflowJobsResponse> getUserWorkflowJobs(
      @retrofit2.http.Query("status") String status,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Get workflow runs
   *
   * @param event workflow event name (optional)
   * @param branch workflow branch (optional)
   * @param status workflow status (pending, queued, in_progress, failure, success, skipped)
   *     (optional)
   * @param actor triggered by user (optional)
   * @param headSha triggering sha of the workflow run (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;ActionWorkflowRunsResponse&gt;
   */
  @GET("user/actions/runs")
  Call<ActionWorkflowRunsResponse> getUserWorkflowRuns(
      @retrofit2.http.Query("event") String event,
      @retrofit2.http.Query("branch") String branch,
      @retrofit2.http.Query("status") String status,
      @retrofit2.http.Query("actor") String actor,
      @retrofit2.http.Query("head_sha") String headSha,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Get a Token to verify
   *
   * @return Call&lt;String&gt;
   */
  @GET("user/gpg_key_token")
  Call<String> getVerificationToken();

  /**
   * Update a user-level runner
   *
   * @param runnerId id of the runner (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("user/actions/runners/{runner_id}")
  Call<Void> updateUserRunner(
      @retrofit2.http.Path("runner_id") String runnerId,
      @retrofit2.http.Body EditActionRunnerOption body);

  /**
   * Create or Update a secret value in a user scope
   *
   * @param secretname name of the secret (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PUT("user/actions/secrets/{secretname}")
  Call<Void> updateUserSecret(
      @retrofit2.http.Path("secretname") String secretname,
      @retrofit2.http.Body CreateOrUpdateSecretOption body);

  /**
   * Update user settings
   *
   * @param body (optional)
   * @return Call&lt;List&lt;UserSettings&gt;&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("user/settings")
  Call<List<UserSettings>> updateUserSettings(@retrofit2.http.Body UserSettingsOptions body);

  /**
   * Update a user-level variable which is created by current doer
   *
   * @param variablename name of the variable (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PUT("user/actions/variables/{variablename}")
  Call<Void> updateUserVariable(
      @retrofit2.http.Path("variablename") String variablename,
      @retrofit2.http.Body UpdateVariableOption body);

  /**
   * Add email addresses
   *
   * @param body (optional)
   * @return Call&lt;List&lt;Email&gt;&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/emails")
  Call<List<Email>> userAddEmail(@retrofit2.http.Body CreateEmailOption body);

  /**
   * Block a user
   *
   * @param username username of the user to block (required)
   * @param note optional note for the block (optional)
   * @return Call&lt;Void&gt;
   */
  @PUT("user/blocks/{username}")
  Call<Void> userBlockUser(
      @retrofit2.http.Path("username") String username, @retrofit2.http.Query("note") String note);

  /**
   * Check if one user is following another user
   *
   * @param username username of the following user (required)
   * @param target username of the followed user (required)
   * @return Call&lt;Void&gt;
   */
  @GET("users/{username}/following/{target}")
  Call<Void> userCheckFollowing(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Path("target") String target);

  /**
   * Check if a user is blocked by the authenticated user
   *
   * @param username username of the user to check (required)
   * @return Call&lt;Void&gt;
   */
  @GET("user/blocks/{username}")
  Call<Void> userCheckUserBlock(@retrofit2.http.Path("username") String username);

  /**
   * Create a hook
   *
   * @param body (required)
   * @return Call&lt;Hook&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/hooks")
  Call<Hook> userCreateHook(@retrofit2.http.Body CreateHookOption body);

  /**
   * creates a new OAuth2 application
   *
   * @param body (required)
   * @return Call&lt;OAuth2Application&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/applications/oauth2")
  Call<OAuth2Application> userCreateOAuth2Application(
      @retrofit2.http.Body CreateOAuth2ApplicationOptions body);

  /**
   * Get an user&#x27;s actions runner registration token
   *
   * @return Call&lt;Void&gt;
   */
  @POST("user/actions/runners/registration-token")
  Call<Void> userCreateRunnerRegistrationToken();

  /**
   * Create an access token
   *
   * @param username username of the user whose token is to be created (required)
   * @param body (optional)
   * @return Call&lt;AccessToken&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("users/{username}/tokens")
  Call<AccessToken> userCreateToken(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Body CreateAccessTokenOption body);

  /**
   * Check whether a user is followed by the authenticated user
   *
   * @param username username of the user to check for authenticated followers (required)
   * @return Call&lt;Void&gt;
   */
  @GET("user/following/{username}")
  Call<Void> userCurrentCheckFollowing(@retrofit2.http.Path("username") String username);

  /**
   * Whether the authenticated is starring the repo
   *
   * @param owner owner of the repo (required)
   * @param repo name of the repo (required)
   * @return Call&lt;Void&gt;
   */
  @GET("user/starred/{owner}/{repo}")
  Call<Void> userCurrentCheckStarring(
      @retrofit2.http.Path("owner") String owner, @retrofit2.http.Path("repo") String repo);

  /**
   * Unfollow a user
   *
   * @param username username of the user to unfollow (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/following/{username}")
  Call<Void> userCurrentDeleteFollow(@retrofit2.http.Path("username") String username);

  /**
   * Remove a GPG key
   *
   * @param id id of key to delete (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/gpg_keys/{id}")
  Call<Void> userCurrentDeleteGPGKey(@retrofit2.http.Path("id") Long id);

  /**
   * Delete a public key
   *
   * @param id id of key to delete (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/keys/{id}")
  Call<Void> userCurrentDeleteKey(@retrofit2.http.Path("id") Long id);

  /**
   * Unstar the given repo
   *
   * @param owner owner of the repo to unstar (required)
   * @param repo name of the repo to unstar (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/starred/{owner}/{repo}")
  Call<Void> userCurrentDeleteStar(
      @retrofit2.http.Path("owner") String owner, @retrofit2.http.Path("repo") String repo);

  /**
   * Get a GPG key
   *
   * @param id id of key to get (required)
   * @return Call&lt;GPGKey&gt;
   */
  @GET("user/gpg_keys/{id}")
  Call<GPGKey> userCurrentGetGPGKey(@retrofit2.http.Path("id") Long id);

  /**
   * Get a public key
   *
   * @param id id of key to get (required)
   * @return Call&lt;PublicKey&gt;
   */
  @GET("user/keys/{id}")
  Call<PublicKey> userCurrentGetKey(@retrofit2.http.Path("id") Long id);

  /**
   * List the authenticated user&#x27;s followers
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("user/followers")
  Call<List<User>> userCurrentListFollowers(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the users that the authenticated user is following
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("user/following")
  Call<List<User>> userCurrentListFollowing(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the authenticated user&#x27;s GPG keys
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;GPGKey&gt;&gt;
   */
  @GET("user/gpg_keys")
  Call<List<GPGKey>> userCurrentListGPGKeys(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the authenticated user&#x27;s public keys
   *
   * @param fingerprint fingerprint of the key (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;PublicKey&gt;&gt;
   */
  @GET("user/keys")
  Call<List<PublicKey>> userCurrentListKeys(
      @retrofit2.http.Query("fingerprint") String fingerprint,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the repos that the authenticated user owns
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("user/repos")
  Call<List<Repository>> userCurrentListRepos(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * The repos that the authenticated user has starred
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("user/starred")
  Call<List<Repository>> userCurrentListStarred(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List repositories watched by the authenticated user
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("user/subscriptions")
  Call<List<Repository>> userCurrentListSubscriptions(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * Create a GPG key
   *
   * @param body (optional)
   * @return Call&lt;GPGKey&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/gpg_keys")
  Call<GPGKey> userCurrentPostGPGKey(@retrofit2.http.Body CreateGPGKeyOption body);

  /**
   * Create a public key
   *
   * @param body (optional)
   * @return Call&lt;PublicKey&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/keys")
  Call<PublicKey> userCurrentPostKey(@retrofit2.http.Body CreateKeyOption body);

  /**
   * Follow a user
   *
   * @param username username of the user to follow (required)
   * @return Call&lt;Void&gt;
   */
  @PUT("user/following/{username}")
  Call<Void> userCurrentPutFollow(@retrofit2.http.Path("username") String username);

  /**
   * Star the given repo
   *
   * @param owner owner of the repo to star (required)
   * @param repo name of the repo to star (required)
   * @return Call&lt;Void&gt;
   */
  @PUT("user/starred/{owner}/{repo}")
  Call<Void> userCurrentPutStar(
      @retrofit2.http.Path("owner") String owner, @retrofit2.http.Path("repo") String repo);

  /**
   * List the current user&#x27;s tracked times
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @param since Only show times updated after the given time. This is a timestamp in RFC 3339
   *     format (optional)
   * @param before Only show times updated before the given time. This is a timestamp in RFC 3339
   *     format (optional)
   * @return Call&lt;List&lt;TrackedTime&gt;&gt;
   */
  @GET("user/times")
  Call<List<TrackedTime>> userCurrentTrackedTimes(
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit,
      @retrofit2.http.Query("since") Date since,
      @retrofit2.http.Query("before") Date before);

  /**
   * delete an access token
   *
   * @param username username of the user whose token is to be deleted (required)
   * @param token token to be deleted, identified by ID and if not available by name (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("users/{username}/tokens/{token}")
  Call<Void> userDeleteAccessToken(
      @retrofit2.http.Path("username") String username, @retrofit2.http.Path("token") String token);

  /**
   * Delete Avatar
   *
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/avatar")
  Call<Void> userDeleteAvatar();

  /**
   * Delete email addresses
   *
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @DELETE("user/emails")
  Call<Void> userDeleteEmail(@retrofit2.http.Body DeleteEmailOption body);

  /**
   * Delete a hook
   *
   * @param id id of the hook to delete (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/hooks/{id}")
  Call<Void> userDeleteHook(@retrofit2.http.Path("id") Long id);

  /**
   * delete an OAuth2 Application
   *
   * @param id token to be deleted (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/applications/oauth2/{id}")
  Call<Void> userDeleteOAuth2Application(@retrofit2.http.Path("id") Long id);

  /**
   * Update a hook
   *
   * @param id id of the hook to update (required)
   * @param body (optional)
   * @return Call&lt;Hook&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("user/hooks/{id}")
  Call<Hook> userEditHook(
      @retrofit2.http.Path("id") Long id, @retrofit2.http.Body EditHookOption body);

  /**
   * Get a user
   *
   * @param username username of the user whose data is to be listed (required)
   * @return Call&lt;User&gt;
   */
  @GET("users/{username}")
  Call<User> userGet(@retrofit2.http.Path("username") String username);

  /**
   * Get the authenticated user
   *
   * @return Call&lt;User&gt;
   */
  @GET("user")
  Call<User> userGetCurrent();

  /**
   * Get a user&#x27;s heatmap
   *
   * @param username username of the user whose heatmap is to be obtained (required)
   * @return Call&lt;List&lt;UserHeatmapData&gt;&gt;
   */
  @GET("users/{username}/heatmap")
  Call<List<UserHeatmapData>> userGetHeatmapData(@retrofit2.http.Path("username") String username);

  /**
   * Get a hook
   *
   * @param id id of the hook to get (required)
   * @return Call&lt;Hook&gt;
   */
  @GET("user/hooks/{id}")
  Call<Hook> userGetHook(@retrofit2.http.Path("id") Long id);

  /**
   * get an OAuth2 Application
   *
   * @param id Application ID to be found (required)
   * @return Call&lt;OAuth2Application&gt;
   */
  @GET("user/applications/oauth2/{id}")
  Call<OAuth2Application> userGetOAuth2Application(@retrofit2.http.Path("id") Long id);

  /**
   * List the authenticated user&#x27;s oauth2 applications
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;OAuth2Application&gt;&gt;
   */
  @GET("user/applications/oauth2")
  Call<List<OAuth2Application>> userGetOauth2Application(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * Get list of all existing stopwatches
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;StopWatch&gt;&gt;
   */
  @GET("user/stopwatches")
  Call<List<StopWatch>> userGetStopWatches(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the authenticated user&#x27;s access tokens
   *
   * @param username username of to user whose access tokens are to be listed (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;AccessToken&gt;&gt;
   */
  @GET("users/{username}/tokens")
  Call<List<AccessToken>> userGetTokens(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List a user&#x27;s activity feeds
   *
   * @param username username of the user whose activity feeds are to be listed (required)
   * @param onlyPerformedBy if true, only show actions performed by the requested user (optional)
   * @param date the date of the activities to be found (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Activity&gt;&gt;
   */
  @GET("users/{username}/activities/feeds")
  Call<List<Activity>> userListActivityFeeds(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("only-performed-by") Boolean onlyPerformedBy,
      @retrofit2.http.Query("date") Date date,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List users blocked by the authenticated user
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("user/blocks")
  Call<List<User>> userListBlocks(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the authenticated user&#x27;s email addresses
   *
   * @return Call&lt;List&lt;Email&gt;&gt;
   */
  @GET("user/emails")
  Call<List<Email>> userListEmails();

  /**
   * List the given user&#x27;s followers
   *
   * @param username username of the user whose followers are to be listed (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("users/{username}/followers")
  Call<List<User>> userListFollowers(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the users that the given user is following
   *
   * @param username username of the user whose followed users are to be listed (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("users/{username}/following")
  Call<List<User>> userListFollowing(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the given user&#x27;s GPG keys
   *
   * @param username username of the user whose GPG key list is to be obtained (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;GPGKey&gt;&gt;
   */
  @GET("users/{username}/gpg_keys")
  Call<List<GPGKey>> userListGPGKeys(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the authenticated user&#x27;s webhooks
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Hook&gt;&gt;
   */
  @GET("user/hooks")
  Call<List<Hook>> userListHooks(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the given user&#x27;s public keys
   *
   * @param username username of the user whose public keys are to be listed (required)
   * @param fingerprint fingerprint of the key (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;PublicKey&gt;&gt;
   */
  @GET("users/{username}/keys")
  Call<List<PublicKey>> userListKeys(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("fingerprint") String fingerprint,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the repos owned by the given user
   *
   * @param username username of the user whose owned repos are to be listed (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("users/{username}/repos")
  Call<List<Repository>> userListRepos(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * The repos that the given user has starred
   *
   * @param username username of the user whose starred repos are to be listed (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("users/{username}/starred")
  Call<List<Repository>> userListStarred(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the repositories watched by a user
   *
   * @param username username of the user whose watched repos are to be listed (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("users/{username}/subscriptions")
  Call<List<Repository>> userListSubscriptions(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List all the teams a user belongs to
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Team&gt;&gt;
   */
  @GET("user/teams")
  Call<List<Team>> userListTeams(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * Search for users
   *
   * @param q keyword (optional)
   * @param uid ID of the user to search for (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;InlineResponse2001&gt;
   */
  @GET("users/search")
  Call<InlineResponse2001> userSearch(
      @retrofit2.http.Query("q") String q,
      @retrofit2.http.Query("uid") Long uid,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Unblock a user
   *
   * @param username username of the user to unblock (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("user/blocks/{username}")
  Call<Void> userUnblockUser(@retrofit2.http.Path("username") String username);

  /**
   * Update Avatar
   *
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("user/avatar")
  Call<Void> userUpdateAvatar(@retrofit2.http.Body UpdateUserAvatarOption body);

  /**
   * update an OAuth2 Application, this includes regenerating the client secret
   *
   * @param body (required)
   * @param id application to be updated (required)
   * @return Call&lt;OAuth2Application&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("user/applications/oauth2/{id}")
  Call<OAuth2Application> userUpdateOAuth2Application(
      @retrofit2.http.Body CreateOAuth2ApplicationOptions body, @retrofit2.http.Path("id") Long id);

  /**
   * Verify a GPG key
   *
   * @return Call&lt;GPGKey&gt;
   */
  @POST("user/gpg_key_verify")
  Call<GPGKey> userVerifyGPGKey();
}
