package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAuditEventDefinitionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"featureCategory\":\"x\"" + ","
            + "\"introducedByIssue\":\"x\"" + "," + "\"introducedByMr\":\"x\"" + "," + "\"milestone\":\"x\"" + ","
            + "\"name\":\"x\"" + "," + "\"savedToDatabase\":true" + "," + "\"streamed\":true" + "}";

    private static List<Object> readWithArguments(final GitLabAuditEventDefinitionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.featureCategory());
        values.add(selector.introducedByIssue());
        values.add(selector.introducedByMr());
        values.add(selector.milestone());
        values.add(selector.name());
        values.add(selector.savedToDatabase());
        values.add(selector.streamed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAuditEventDefinitionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAuditEventDefinitionSelectorImpl::new,
                GitLabAuditEventDefinitionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", true, true);
    }
}
