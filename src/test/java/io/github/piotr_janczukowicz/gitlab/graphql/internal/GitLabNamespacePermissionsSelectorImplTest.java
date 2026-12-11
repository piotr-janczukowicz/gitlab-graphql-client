package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespacePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"adminIssue\":true" + "," + "\"adminLabel\":true" + ","
            + "\"adminProject\":true" + "," + "\"bulkAdminEpic\":true" + "," + "\"createEpic\":true" + ","
            + "\"createGovernPolicy\":true" + "," + "\"createLabel\":true" + "," + "\"createProjects\":true" + ","
            + "\"createSavedView\":true" + "," + "\"createSecurityPolicy\":true" + "," + "\"createTestCase\":true" + ","
            + "\"createWorkItem\":true" + "," + "\"generateDescription\":true" + "," + "\"importIssues\":true" + ","
            + "\"importWorkItems\":true" + "," + "\"modifySecurityPolicy\":true" + "," + "\"readCrmContact\":true" + ","
            + "\"readCrmOrganization\":true" + "," + "\"readNamespace\":true" + "," + "\"setNewWorkItemMetadata\":true"
            + "," + "\"updateSecurityOrchestrationPolicyProject\":true" + "}";

    private static List<Object> readWithArguments(final GitLabNamespacePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.adminIssue());
        values.add(selector.adminLabel());
        values.add(selector.adminProject());
        values.add(selector.bulkAdminEpic());
        values.add(selector.createEpic());
        values.add(selector.createGovernPolicy());
        values.add(selector.createLabel());
        values.add(selector.createProjects());
        values.add(selector.createSavedView());
        values.add(selector.createSecurityPolicy());
        values.add(selector.createTestCase());
        values.add(selector.createWorkItem());
        values.add(selector.generateDescription());
        values.add(selector.importIssues());
        values.add(selector.importWorkItems());
        values.add(selector.modifySecurityPolicy());
        values.add(selector.readCrmContact());
        values.add(selector.readCrmOrganization());
        values.add(selector.readNamespace());
        values.add(selector.setNewWorkItemMetadata());
        values.add(selector.updateSecurityOrchestrationPolicyProject());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespacePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNamespacePermissionsSelectorImpl::new,
                GitLabNamespacePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true,
                        true, true, true, true, true);
    }
}
