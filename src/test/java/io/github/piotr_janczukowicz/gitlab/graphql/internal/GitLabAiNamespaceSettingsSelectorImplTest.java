package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPromptInjectionProtectionLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiNamespaceSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"aiCatalogRestrictedToGroupHierarchy\":true" + ","
            + "\"duoProjectMemoryEnabled\":true" + "," + "\"duoWorkflowMcpEnabled\":true" + ","
            + "\"externalAgentAuditEventContentEnabled\":true" + "," + "\"fileAttachmentsAllowed\":true" + ","
            + "\"promptInjectionProtectionLevel\":\"NO_CHECKS\"" + "," + "\"webSearchEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabAiNamespaceSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.aiCatalogRestrictedToGroupHierarchy());
        values.add(selector.duoProjectMemoryEnabled());
        values.add(selector.duoWorkflowMcpEnabled());
        values.add(selector.externalAgentAuditEventContentEnabled());
        values.add(selector.fileAttachmentsAllowed());
        values.add(selector.promptInjectionProtectionLevel());
        values.add(selector.webSearchEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiNamespaceSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiNamespaceSettingsSelectorImpl::new,
                GitLabAiNamespaceSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(true, true, true, true, true, GitLabPromptInjectionProtectionLevel.NO_CHECKS, true);
    }
}
