package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminAiCatalogItem\":true" + ","
            + "\"adminAiCatalogItemConsumer\":true" + "," + "\"adminAllResources\":true" + "," + "\"adminIssue\":true"
            + "," + "\"adminOperations\":true" + "," + "\"adminPathLocks\":true" + "," + "\"adminProject\":true" + ","
            + "\"adminRemoteMirror\":true" + "," + "\"adminWiki\":true" + "," + "\"adminWorkItemLifecycle\":true" + ","
            + "\"archiveProject\":true" + "," + "\"canLeave\":true" + "," + "\"changeNamespace\":true" + ","
            + "\"changeVisibilityLevel\":true" + "," + "\"createAiCatalogItemConsumer\":true" + ","
            + "\"createDeployment\":true" + "," + "\"createDesign\":true" + "," + "\"createIssue\":true" + ","
            + "\"createLabel\":true" + "," + "\"createMergeRequestFrom\":true" + "," + "\"createMergeRequestIn\":true"
            + "," + "\"createPages\":true" + "," + "\"createPathLock\":true" + "," + "\"createPipeline\":true" + ","
            + "\"createPipelineSchedule\":true" + "," + "\"createSnippet\":true" + "," + "\"createWiki\":true" + ","
            + "\"createWorkItem\":true" + "," + "\"deletePathLock\":true" + "," + "\"destroyDesign\":true" + ","
            + "\"destroyPages\":true" + "," + "\"destroyWiki\":true" + "," + "\"downloadCode\":true" + ","
            + "\"downloadWikiCode\":true" + "," + "\"forkProject\":true" + "," + "\"generateDescription\":true" + ","
            + "\"importIssues\":true" + "," + "\"moveDesign\":true" + "," + "\"pushCode\":true" + ","
            + "\"pushToDeleteProtectedBranch\":true" + "," + "\"readAiCatalogItem\":true" + ","
            + "\"readAiCatalogItemConsumer\":true" + "," + "\"readCommitStatus\":true" + "," + "\"readCrmContact\":true"
            + "," + "\"readCrmOrganization\":true" + "," + "\"readCycleAnalytics\":true" + "," + "\"readDesign\":true"
            + "," + "\"readDora4Analytics\":true" + "," + "\"readEnvironment\":true" + "," + "\"readMergeRequest\":true"
            + "," + "\"readPagesContent\":true" + "," + "\"readPathLocks\":true" + "," + "\"readProAiAnalytics\":true"
            + "," + "\"readProject\":true" + "," + "\"readProjectComponentUsages\":true" + ","
            + "\"readProjectMember\":true" + "," + "\"readRunnerCloudProvisioningInfo\":true" + ","
            + "\"readSecurityResource\":true" + "," + "\"readWiki\":true" + "," + "\"removeForkProject\":true" + ","
            + "\"removePages\":true" + "," + "\"removeProject\":true" + "," + "\"renameProject\":true" + ","
            + "\"requestAccess\":true" + "," + "\"updateDesign\":true" + "," + "\"updatePages\":true" + ","
            + "\"updateWiki\":true" + "," + "\"uploadFile\":true" + "," + "\"viewEditPage\":true" + "}";

    @SuppressWarnings("PMD.NcssCount")
    private static List<Object> readWithArguments(final GitLabProjectPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminAiCatalogItem());
        values.add(selector.adminAiCatalogItemConsumer());
        values.add(selector.adminAllResources());
        values.add(selector.adminIssue());
        values.add(selector.adminOperations());
        values.add(selector.adminPathLocks());
        values.add(selector.adminProject());
        values.add(selector.adminRemoteMirror());
        values.add(selector.adminWiki());
        values.add(selector.adminWorkItemLifecycle());
        values.add(selector.archiveProject());
        values.add(selector.canLeave());
        values.add(selector.changeNamespace());
        values.add(selector.changeVisibilityLevel());
        values.add(selector.createAiCatalogItemConsumer());
        values.add(selector.createDeployment());
        values.add(selector.createDesign());
        values.add(selector.createIssue());
        values.add(selector.createLabel());
        values.add(selector.createMergeRequestFrom());
        values.add(selector.createMergeRequestIn());
        values.add(selector.createPages());
        values.add(selector.createPathLock());
        values.add(selector.createPipeline());
        values.add(selector.createPipelineSchedule());
        values.add(selector.createSnippet());
        values.add(selector.createWiki());
        values.add(selector.createWorkItem());
        values.add(selector.deletePathLock());
        values.add(selector.destroyDesign());
        values.add(selector.destroyPages());
        values.add(selector.destroyWiki());
        values.add(selector.downloadCode());
        values.add(selector.downloadWikiCode());
        values.add(selector.forkProject());
        values.add(selector.generateDescription());
        values.add(selector.importIssues());
        values.add(selector.moveDesign());
        values.add(selector.pushCode());
        values.add(selector.pushToDeleteProtectedBranch());
        values.add(selector.readAiCatalogItem());
        values.add(selector.readAiCatalogItemConsumer());
        values.add(selector.readCommitStatus());
        values.add(selector.readCrmContact());
        values.add(selector.readCrmOrganization());
        values.add(selector.readCycleAnalytics());
        values.add(selector.readDesign());
        values.add(selector.readDora4Analytics());
        values.add(selector.readEnvironment());
        values.add(selector.readMergeRequest());
        values.add(selector.readPagesContent());
        values.add(selector.readPathLocks());
        values.add(selector.readProAiAnalytics());
        values.add(selector.readProject());
        values.add(selector.readProjectComponentUsages());
        values.add(selector.readProjectMember());
        values.add(selector.readRunnerCloudProvisioningInfo());
        values.add(selector.readSecurityResource());
        values.add(selector.readWiki());
        values.add(selector.removeForkProject());
        values.add(selector.removePages());
        values.add(selector.removeProject());
        values.add(selector.renameProject());
        values.add(selector.requestAccess());
        values.add(selector.updateDesign());
        values.add(selector.updatePages());
        values.add(selector.updateWiki());
        values.add(selector.uploadFile());
        values.add(selector.viewEditPage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectPermissionsSelectorImpl::new,
                GitLabProjectPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
                        true, true, true, true, true);
    }
}
