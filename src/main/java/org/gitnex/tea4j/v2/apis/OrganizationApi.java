package org.gitnex.tea4j.v2.apis;

import java.util.Date;
import java.util.List;
import org.gitnex.tea4j.v2.CollectionFormats.*;
import org.gitnex.tea4j.v2.models.ActionVariable;
import org.gitnex.tea4j.v2.models.ActionWorkflowJobsResponse;
import org.gitnex.tea4j.v2.models.ActionWorkflowRunsResponse;
import org.gitnex.tea4j.v2.models.Activity;
import org.gitnex.tea4j.v2.models.CreateHookOption;
import org.gitnex.tea4j.v2.models.CreateLabelOption;
import org.gitnex.tea4j.v2.models.CreateOrUpdateSecretOption;
import org.gitnex.tea4j.v2.models.CreateOrgOption;
import org.gitnex.tea4j.v2.models.CreateRepoOption;
import org.gitnex.tea4j.v2.models.CreateTeamOption;
import org.gitnex.tea4j.v2.models.CreateVariableOption;
import org.gitnex.tea4j.v2.models.EditActionRunnerOption;
import org.gitnex.tea4j.v2.models.EditHookOption;
import org.gitnex.tea4j.v2.models.EditLabelOption;
import org.gitnex.tea4j.v2.models.EditOrgOption;
import org.gitnex.tea4j.v2.models.EditTeamOption;
import org.gitnex.tea4j.v2.models.Hook;
import org.gitnex.tea4j.v2.models.InlineResponse200;
import org.gitnex.tea4j.v2.models.Label;
import org.gitnex.tea4j.v2.models.Organization;
import org.gitnex.tea4j.v2.models.OrganizationPermissions;
import org.gitnex.tea4j.v2.models.RenameOrgOption;
import org.gitnex.tea4j.v2.models.Repository;
import org.gitnex.tea4j.v2.models.Secret;
import org.gitnex.tea4j.v2.models.Team;
import org.gitnex.tea4j.v2.models.UpdateUserAvatarOption;
import org.gitnex.tea4j.v2.models.UpdateVariableOption;
import org.gitnex.tea4j.v2.models.User;
import retrofit2.Call;
import retrofit2.http.*;

public interface OrganizationApi {
  /**
   * Create a repository in an organization
   *
   * @param org name of organization (required)
   * @param body (optional)
   * @return Call&lt;Repository&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs/{org}/repos")
  Call<Repository> createOrgRepo(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Body CreateRepoOption body);

  /**
   * Create a repository in an organization
   *
   * @param org name of organization (required)
   * @param body (optional)
   * @return Call&lt;Repository&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("org/{org}/repos")
  Call<Repository> createOrgRepoDeprecated(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Body CreateRepoOption body);

  /**
   * Create an org-level variable
   *
   * @param org name of the organization (required)
   * @param variablename name of the variable (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs/{org}/actions/variables/{variablename}")
  Call<Void> createOrgVariable(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("variablename") String variablename,
      @retrofit2.http.Body CreateVariableOption body);

  /**
   * Delete an org-level runner
   *
   * @param org name of the organization (required)
   * @param runnerId id of the runner (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/actions/runners/{runner_id}")
  Call<Void> deleteOrgRunner(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("runner_id") String runnerId);

  /**
   * Delete a secret in an organization
   *
   * @param org name of organization (required)
   * @param secretname name of the secret (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/actions/secrets/{secretname}")
  Call<Void> deleteOrgSecret(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("secretname") String secretname);

  /**
   * Delete an org-level variable
   *
   * @param org name of the organization (required)
   * @param variablename name of the variable (required)
   * @return Call&lt;ActionVariable&gt;
   */
  @DELETE("orgs/{org}/actions/variables/{variablename}")
  Call<ActionVariable> deleteOrgVariable(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("variablename") String variablename);

  /**
   * Get an org-level runner
   *
   * @param org name of the organization (required)
   * @param runnerId id of the runner (required)
   * @return Call&lt;Void&gt;
   */
  @GET("orgs/{org}/actions/runners/{runner_id}")
  Call<Void> getOrgRunner(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("runner_id") String runnerId);

  /**
   * Get org-level runners
   *
   * @param org name of the organization (required)
   * @param disabled filter by disabled status (true or false) (optional)
   * @return Call&lt;Void&gt;
   */
  @GET("orgs/{org}/actions/runners")
  Call<Void> getOrgRunners(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Query("disabled") Boolean disabled);

  /**
   * Get an org-level variable
   *
   * @param org name of the organization (required)
   * @param variablename name of the variable (required)
   * @return Call&lt;ActionVariable&gt;
   */
  @GET("orgs/{org}/actions/variables/{variablename}")
  Call<ActionVariable> getOrgVariable(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("variablename") String variablename);

  /**
   * Get an org-level variables list
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;ActionVariable&gt;&gt;
   */
  @GET("orgs/{org}/actions/variables")
  Call<List<ActionVariable>> getOrgVariablesList(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Get org-level workflow jobs
   *
   * @param org name of the organization (required)
   * @param status workflow status (pending, queued, in_progress, failure, success, skipped)
   *     (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;ActionWorkflowJobsResponse&gt;
   */
  @GET("orgs/{org}/actions/jobs")
  Call<ActionWorkflowJobsResponse> getOrgWorkflowJobs(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("status") String status,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Get org-level workflow runs
   *
   * @param org name of the organization (required)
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
  @GET("orgs/{org}/actions/runs")
  Call<ActionWorkflowRunsResponse> getOrgWorkflowRuns(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("event") String event,
      @retrofit2.http.Query("branch") String branch,
      @retrofit2.http.Query("status") String status,
      @retrofit2.http.Query("actor") String actor,
      @retrofit2.http.Query("head_sha") String headSha,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Add a team member
   *
   * @param id id of the team (required)
   * @param username username of the user to add to a team (required)
   * @return Call&lt;Void&gt;
   */
  @PUT("teams/{id}/members/{username}")
  Call<Void> orgAddTeamMember(
      @retrofit2.http.Path("id") Long id, @retrofit2.http.Path("username") String username);

  /**
   * Add a repository to a team
   *
   * @param id id of the team (required)
   * @param org organization that owns the repo to add (required)
   * @param repo name of the repo to add (required)
   * @return Call&lt;Void&gt;
   */
  @PUT("teams/{id}/repos/{org}/{repo}")
  Call<Void> orgAddTeamRepository(
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("repo") String repo);

  /**
   * Conceal a user&#x27;s membership
   *
   * @param org name of the organization (required)
   * @param username username of the user whose membership is to be concealed (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/public_members/{username}")
  Call<Void> orgConcealMember(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("username") String username);

  /**
   * Create an organization
   *
   * @param body (required)
   * @return Call&lt;Organization&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs")
  Call<Organization> orgCreate(@retrofit2.http.Body CreateOrgOption body);

  /**
   * Create a hook
   *
   * @param body (required)
   * @param org name of the organization (required)
   * @return Call&lt;Hook&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs/{org}/hooks")
  Call<Hook> orgCreateHook(
      @retrofit2.http.Body CreateHookOption body, @retrofit2.http.Path("org") String org);

  /**
   * Create a label for an organization
   *
   * @param org name of the organization (required)
   * @param body (optional)
   * @return Call&lt;Label&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs/{org}/labels")
  Call<Label> orgCreateLabel(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Body CreateLabelOption body);

  /**
   * Get an organization&#x27;s actions runner registration token
   *
   * @param org name of the organization (required)
   * @return Call&lt;Void&gt;
   */
  @POST("orgs/{org}/actions/runners/registration-token")
  Call<Void> orgCreateRunnerRegistrationToken(@retrofit2.http.Path("org") String org);

  /**
   * Create a team
   *
   * @param org name of the organization (required)
   * @param body (optional)
   * @return Call&lt;Team&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs/{org}/teams")
  Call<Team> orgCreateTeam(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Body CreateTeamOption body);

  /**
   * Delete an organization
   *
   * @param org organization that is to be deleted (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}")
  Call<Void> orgDelete(@retrofit2.http.Path("org") String org);

  /**
   * Delete Avatar
   *
   * @param org name of the organization (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/avatar")
  Call<Void> orgDeleteAvatar(@retrofit2.http.Path("org") String org);

  /**
   * Delete a hook
   *
   * @param org name of the organization (required)
   * @param id id of the hook to delete (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/hooks/{id}")
  Call<Void> orgDeleteHook(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("id") Long id);

  /**
   * Delete a label
   *
   * @param org name of the organization (required)
   * @param id id of the label to delete (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/labels/{id}")
  Call<Void> orgDeleteLabel(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("id") Long id);

  /**
   * Remove a member from an organization
   *
   * @param org name of the organization (required)
   * @param username username of the user to remove from the organization (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/members/{username}")
  Call<Void> orgDeleteMember(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("username") String username);

  /**
   * Delete a team
   *
   * @param id id of the team to delete (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("teams/{id}")
  Call<Void> orgDeleteTeam(@retrofit2.http.Path("id") Long id);

  /**
   * Edit an organization
   *
   * @param body (required)
   * @param org name of the organization to edit (required)
   * @return Call&lt;Organization&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("orgs/{org}")
  Call<Organization> orgEdit(
      @retrofit2.http.Body EditOrgOption body, @retrofit2.http.Path("org") String org);

  /**
   * Update a hook
   *
   * @param org name of the organization (required)
   * @param id id of the hook to update (required)
   * @param body (optional)
   * @return Call&lt;Hook&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("orgs/{org}/hooks/{id}")
  Call<Hook> orgEditHook(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Body EditHookOption body);

  /**
   * Update a label
   *
   * @param org name of the organization (required)
   * @param id id of the label to edit (required)
   * @param body (optional)
   * @return Call&lt;Label&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("orgs/{org}/labels/{id}")
  Call<Label> orgEditLabel(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Body EditLabelOption body);

  /**
   * Edit a team
   *
   * @param id id of the team to edit (required)
   * @param body (optional)
   * @return Call&lt;Team&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("teams/{id}")
  Call<Team> orgEditTeam(
      @retrofit2.http.Path("id") Integer id, @retrofit2.http.Body EditTeamOption body);

  /**
   * Get an organization
   *
   * @param org name of the organization to get (required)
   * @return Call&lt;Organization&gt;
   */
  @GET("orgs/{org}")
  Call<Organization> orgGet(@retrofit2.http.Path("org") String org);

  /**
   * Get list of organizations
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Organization&gt;&gt;
   */
  @GET("orgs")
  Call<List<Organization>> orgGetAll(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * Get a hook
   *
   * @param org name of the organization (required)
   * @param id id of the hook to get (required)
   * @return Call&lt;Hook&gt;
   */
  @GET("orgs/{org}/hooks/{id}")
  Call<Hook> orgGetHook(@retrofit2.http.Path("org") String org, @retrofit2.http.Path("id") Long id);

  /**
   * Get a single label
   *
   * @param org name of the organization (required)
   * @param id id of the label to get (required)
   * @return Call&lt;Label&gt;
   */
  @GET("orgs/{org}/labels/{id}")
  Call<Label> orgGetLabel(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("id") Long id);

  /**
   * Get a team
   *
   * @param id id of the team to get (required)
   * @return Call&lt;Team&gt;
   */
  @GET("teams/{id}")
  Call<Team> orgGetTeam(@retrofit2.http.Path("id") Long id);

  /**
   * Get user permissions in organization
   *
   * @param username username of the user whose permissions are to be obtained (required)
   * @param org name of the organization (required)
   * @return Call&lt;OrganizationPermissions&gt;
   */
  @GET("users/{username}/orgs/{org}/permissions")
  Call<OrganizationPermissions> orgGetUserPermissions(
      @retrofit2.http.Path("username") String username, @retrofit2.http.Path("org") String org);

  /**
   * Check if a user is a member of an organization
   *
   * @param org name of the organization (required)
   * @param username username of the user to check for an organization membership (required)
   * @return Call&lt;Void&gt;
   */
  @GET("orgs/{org}/members/{username}")
  Call<Void> orgIsMember(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("username") String username);

  /**
   * Check if a user is a public member of an organization
   *
   * @param org name of the organization (required)
   * @param username username of the user to check for a public organization membership (required)
   * @return Call&lt;Void&gt;
   */
  @GET("orgs/{org}/public_members/{username}")
  Call<Void> orgIsPublicMember(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("username") String username);

  /**
   * List an organization&#x27;s actions secrets
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Secret&gt;&gt;
   */
  @GET("orgs/{org}/actions/secrets")
  Call<List<Secret>> orgListActionsSecrets(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List an organization&#x27;s activity feeds
   *
   * @param org name of the org (required)
   * @param date the date of the activities to be found (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Activity&gt;&gt;
   */
  @GET("orgs/{org}/activities/feeds")
  Call<List<Activity>> orgListActivityFeeds(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("date") Date date,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List the current user&#x27;s organizations
   *
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Organization&gt;&gt;
   */
  @GET("user/orgs")
  Call<List<Organization>> orgListCurrentUserOrgs(
      @retrofit2.http.Query("page") Integer page, @retrofit2.http.Query("limit") Integer limit);

  /**
   * List an organization&#x27;s webhooks
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Hook&gt;&gt;
   */
  @GET("orgs/{org}/hooks")
  Call<List<Hook>> orgListHooks(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List an organization&#x27;s labels
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Label&gt;&gt;
   */
  @GET("orgs/{org}/labels")
  Call<List<Label>> orgListLabels(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List an organization&#x27;s members
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("orgs/{org}/members")
  Call<List<User>> orgListMembers(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List an organization&#x27;s public members
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("orgs/{org}/public_members")
  Call<List<User>> orgListPublicMembers(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List an organization&#x27;s repos
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("orgs/{org}/repos")
  Call<List<Repository>> orgListRepos(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List a team&#x27;s activity feeds
   *
   * @param id id of the team (required)
   * @param date the date of the activities to be found (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Activity&gt;&gt;
   */
  @GET("teams/{id}/activities/feeds")
  Call<List<Activity>> orgListTeamActivityFeeds(
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Query("date") Date date,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List a particular member of team
   *
   * @param id id of the team (required)
   * @param username username of the user whose data is to be listed (required)
   * @return Call&lt;User&gt;
   */
  @GET("teams/{id}/members/{username}")
  Call<User> orgListTeamMember(
      @retrofit2.http.Path("id") Long id, @retrofit2.http.Path("username") String username);

  /**
   * List a team&#x27;s members
   *
   * @param id id of the team (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("teams/{id}/members")
  Call<List<User>> orgListTeamMembers(
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List a particular repo of team
   *
   * @param id id of the team (required)
   * @param org organization that owns the repo to list (required)
   * @param repo name of the repo to list (required)
   * @return Call&lt;Repository&gt;
   */
  @GET("teams/{id}/repos/{org}/{repo}")
  Call<Repository> orgListTeamRepo(
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("repo") String repo);

  /**
   * List a team&#x27;s repos
   *
   * @param id id of the team (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Repository&gt;&gt;
   */
  @GET("teams/{id}/repos")
  Call<List<Repository>> orgListTeamRepos(
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List an organization&#x27;s teams
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Team&gt;&gt;
   */
  @GET("orgs/{org}/teams")
  Call<List<Team>> orgListTeams(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * List a user&#x27;s organizations
   *
   * @param username username of the user whose organizations are to be listed (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;Organization&gt;&gt;
   */
  @GET("users/{username}/orgs")
  Call<List<Organization>> orgListUserOrgs(
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Publicize a user&#x27;s membership
   *
   * @param org name of the organization (required)
   * @param username username of the user whose membership is to be publicized (required)
   * @return Call&lt;Void&gt;
   */
  @PUT("orgs/{org}/public_members/{username}")
  Call<Void> orgPublicizeMember(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("username") String username);

  /**
   * Remove a team member
   *
   * @param id id of the team (required)
   * @param username username of the user to remove from a team (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("teams/{id}/members/{username}")
  Call<Void> orgRemoveTeamMember(
      @retrofit2.http.Path("id") Long id, @retrofit2.http.Path("username") String username);

  /**
   * Remove a repository from a team This does not delete the repository, it only removes the
   * repository from the team.
   *
   * @param id id of the team (required)
   * @param org organization that owns the repo to remove (required)
   * @param repo name of the repo to remove (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("teams/{id}/repos/{org}/{repo}")
  Call<Void> orgRemoveTeamRepository(
      @retrofit2.http.Path("id") Long id,
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("repo") String repo);

  /**
   * Update Avatar
   *
   * @param org name of the organization (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs/{org}/avatar")
  Call<Void> orgUpdateAvatar(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Body UpdateUserAvatarOption body);

  /**
   * Block a user
   *
   * @param org name of the organization (required)
   * @param username username of the user to block (required)
   * @param note optional note for the block (optional)
   * @return Call&lt;Void&gt;
   */
  @PUT("orgs/{org}/blocks/{username}")
  Call<Void> organizationBlockUser(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("username") String username,
      @retrofit2.http.Query("note") String note);

  /**
   * Check if a user is blocked by the organization
   *
   * @param org name of the organization (required)
   * @param username username of the user to check (required)
   * @return Call&lt;Void&gt;
   */
  @GET("orgs/{org}/blocks/{username}")
  Call<Void> organizationCheckUserBlock(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("username") String username);

  /**
   * List users blocked by the organization
   *
   * @param org name of the organization (required)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;List&lt;User&gt;&gt;
   */
  @GET("orgs/{org}/blocks")
  Call<List<User>> organizationListBlocks(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Unblock a user
   *
   * @param org name of the organization (required)
   * @param username username of the user to unblock (required)
   * @return Call&lt;Void&gt;
   */
  @DELETE("orgs/{org}/blocks/{username}")
  Call<Void> organizationUnblockUser(
      @retrofit2.http.Path("org") String org, @retrofit2.http.Path("username") String username);

  /**
   * Rename an organization
   *
   * @param body (required)
   * @param org existing org name (required)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("orgs/{org}/rename")
  Call<Void> renameOrg(
      @retrofit2.http.Body RenameOrgOption body, @retrofit2.http.Path("org") String org);

  /**
   * Search for teams within an organization
   *
   * @param org name of the organization (required)
   * @param q keywords to search (optional)
   * @param includeDesc include search within team description (defaults to true) (optional)
   * @param page page number of results to return (1-based) (optional)
   * @param limit page size of results (optional)
   * @return Call&lt;InlineResponse200&gt;
   */
  @GET("orgs/{org}/teams/search")
  Call<InlineResponse200> teamSearch(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Query("q") String q,
      @retrofit2.http.Query("include_desc") Boolean includeDesc,
      @retrofit2.http.Query("page") Integer page,
      @retrofit2.http.Query("limit") Integer limit);

  /**
   * Update an org-level runner
   *
   * @param org name of the organization (required)
   * @param runnerId id of the runner (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PATCH("orgs/{org}/actions/runners/{runner_id}")
  Call<Void> updateOrgRunner(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("runner_id") String runnerId,
      @retrofit2.http.Body EditActionRunnerOption body);

  /**
   * Create or Update a secret value in an organization
   *
   * @param org name of organization (required)
   * @param secretname name of the secret (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PUT("orgs/{org}/actions/secrets/{secretname}")
  Call<Void> updateOrgSecret(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("secretname") String secretname,
      @retrofit2.http.Body CreateOrUpdateSecretOption body);

  /**
   * Update an org-level variable
   *
   * @param org name of the organization (required)
   * @param variablename name of the variable (required)
   * @param body (optional)
   * @return Call&lt;Void&gt;
   */
  @Headers({"Content-Type:application/json"})
  @PUT("orgs/{org}/actions/variables/{variablename}")
  Call<Void> updateOrgVariable(
      @retrofit2.http.Path("org") String org,
      @retrofit2.http.Path("variablename") String variablename,
      @retrofit2.http.Body UpdateVariableOption body);
}
