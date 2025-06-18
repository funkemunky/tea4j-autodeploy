package org.gitnex.tea4j.v2.apis;

import java.util.List;
import org.gitnex.tea4j.v2.CollectionFormats.*;
import org.gitnex.tea4j.v2.models.GitignoreTemplateInfo;
import org.gitnex.tea4j.v2.models.LabelTemplate;
import org.gitnex.tea4j.v2.models.LicenseTemplateInfo;
import org.gitnex.tea4j.v2.models.LicensesTemplateListEntry;
import org.gitnex.tea4j.v2.models.MarkdownOption;
import org.gitnex.tea4j.v2.models.MarkupOption;
import org.gitnex.tea4j.v2.models.NodeInfo;
import org.gitnex.tea4j.v2.models.ServerVersion;
import retrofit2.Call;
import retrofit2.http.*;

public interface MiscellaneousApi {
  /**
   * Returns information about a gitignore template
   *
   * @param name name of the template (required)
   * @return Call&lt;GitignoreTemplateInfo&gt;
   */
  @GET("gitignore/templates/{name}")
  Call<GitignoreTemplateInfo> getGitignoreTemplateInfo(@retrofit2.http.Path("name") String name);

  /**
   * Returns all labels in a template
   *
   * @param name name of the template (required)
   * @return Call&lt;List&lt;LabelTemplate&gt;&gt;
   */
  @GET("label/templates/{name}")
  Call<List<LabelTemplate>> getLabelTemplateInfo(@retrofit2.http.Path("name") String name);

  /**
   * Returns information about a license template
   *
   * @param name name of the license (required)
   * @return Call&lt;LicenseTemplateInfo&gt;
   */
  @GET("licenses/{name}")
  Call<LicenseTemplateInfo> getLicenseTemplateInfo(@retrofit2.http.Path("name") String name);

  /**
   * Returns the nodeinfo of the Gitea application
   *
   * @return Call&lt;NodeInfo&gt;
   */
  @GET("nodeinfo")
  Call<NodeInfo> getNodeInfo();

  /**
   * Get default signing-key.gpg
   *
   * @return Call&lt;String&gt;
   */
  @GET("signing-key.gpg")
  Call<String> getSigningKey();

  /**
   * Get default signing-key.pub
   *
   * @return Call&lt;String&gt;
   */
  @GET("signing-key.pub")
  Call<String> getSigningKeySSH();

  /**
   * Returns the version of the Gitea application
   *
   * @return Call&lt;ServerVersion&gt;
   */
  @GET("version")
  Call<ServerVersion> getVersion();

  /**
   * Returns a list of all gitignore templates
   *
   * @return Call&lt;List&lt;String&gt;&gt;
   */
  @GET("gitignore/templates")
  Call<List<String>> listGitignoresTemplates();

  /**
   * Returns a list of all label templates
   *
   * @return Call&lt;List&lt;String&gt;&gt;
   */
  @GET("label/templates")
  Call<List<String>> listLabelTemplates();

  /**
   * Returns a list of all license templates
   *
   * @return Call&lt;List&lt;LicensesTemplateListEntry&gt;&gt;
   */
  @GET("licenses")
  Call<List<LicensesTemplateListEntry>> listLicenseTemplates();

  /**
   * Render a markdown document as HTML
   *
   * @param body (optional)
   * @return Call&lt;String&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("markdown")
  Call<String> renderMarkdown(@retrofit2.http.Body MarkdownOption body);

  /**
   * Render raw markdown as HTML
   *
   * @param body Request body to render (required)
   * @return Call&lt;String&gt;
   */
  @Headers({"Content-Type:text/plain"})
  @POST("markdown/raw")
  Call<String> renderMarkdownRaw(@retrofit2.http.Body String body);

  /**
   * Render a markup document as HTML
   *
   * @param body (optional)
   * @return Call&lt;String&gt;
   */
  @Headers({"Content-Type:application/json"})
  @POST("markup")
  Call<String> renderMarkup(@retrofit2.http.Body MarkupOption body);
}
