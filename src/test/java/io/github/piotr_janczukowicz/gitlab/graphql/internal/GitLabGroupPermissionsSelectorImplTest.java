package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminAiCatalogItemConsumer\":true" + ","
            + "\"adminAllResources\":true" + "," + "\"adminIssue\":true" + "," + "\"adminWorkItemLifecycle\":true" + ","
            + "\"applySecurityScanProfiles\":true" + "," + "\"archiveGroup\":true" + "," + "\"canLeave\":true" + ","
            + "\"changeGroup\":true" + "," + "\"createCustomEmoji\":true" + "," + "\"createProjects\":true" + ","
            + "\"createSecurityScanProfiles\":true" + "," + "\"deleteSecurityScanProfiles\":true" + ","
            + "\"enableDependencyFirewall\":true" + "," + "\"generateDescription\":true" + ","
            + "\"readCrmContact\":true" + "," + "\"readCrmOrganization\":true" + "," + "\"readCycleAnalytics\":true"
            + "," + "\"readDora4Analytics\":true" + "," + "\"readEnterpriseAiAnalytics\":true" + ","
            + "\"readGroup\":true" + "," + "\"readOrbitSetting\":true" + "," + "\"readOrbitTrial\":true" + ","
            + "\"readProAiAnalytics\":true" + "," + "\"readRunnerCloudProvisioningInfo\":true" + ","
            + "\"readSecurityResource\":true" + "," + "\"readSecurityScanProfiles\":true" + "," + "\"removeGroup\":true"
            + "," + "\"startOrbitTrial\":true" + "," + "\"updateKnowledgeGraphSetting\":true" + ","
            + "\"updateSecurityScanProfiles\":true" + "," + "\"viewEditPage\":true" + "}";

    private static List<Object> readWithArguments(final GitLabGroupPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminAiCatalogItemConsumer());
        values.add(selector.adminAllResources());
        values.add(selector.adminIssue());
        values.add(selector.adminWorkItemLifecycle());
        values.add(selector.applySecurityScanProfiles());
        values.add(selector.archiveGroup());
        values.add(selector.canLeave());
        values.add(selector.changeGroup());
        values.add(selector.createCustomEmoji());
        values.add(selector.createProjects());
        values.add(selector.createSecurityScanProfiles());
        values.add(selector.deleteSecurityScanProfiles());
        values.add(selector.enableDependencyFirewall());
        values.add(selector.generateDescription());
        values.add(selector.readCrmContact());
        values.add(selector.readCrmOrganization());
        values.add(selector.readCycleAnalytics());
        values.add(selector.readDora4Analytics());
        values.add(selector.readEnterpriseAiAnalytics());
        values.add(selector.readGroup());
        values.add(selector.readOrbitSetting());
        values.add(selector.readOrbitTrial());
        values.add(selector.readProAiAnalytics());
        values.add(selector.readRunnerCloudProvisioningInfo());
        values.add(selector.readSecurityResource());
        values.add(selector.readSecurityScanProfiles());
        values.add(selector.removeGroup());
        values.add(selector.startOrbitTrial());
        values.add(selector.updateKnowledgeGraphSetting());
        values.add(selector.updateSecurityScanProfiles());
        values.add(selector.viewEditPage());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupPermissionsSelectorImpl::new,
                GitLabGroupPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true);
    }
}
