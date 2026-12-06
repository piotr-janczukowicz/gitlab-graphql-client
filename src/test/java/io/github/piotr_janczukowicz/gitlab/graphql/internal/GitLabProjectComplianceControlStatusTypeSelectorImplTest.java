package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementsControlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceControlStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectComplianceControlStatusTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"complianceRequirementsControl\":{\"controlType\": \"x\"}" + ","
            + "\"id\":\"x\"" + "," + "\"status\":\"PASS\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectComplianceControlStatusTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.complianceRequirementsControl(GitLabComplianceRequirementsControlSelector::controlType));
        values.add(selector.id());
        values.add(selector.status());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectComplianceControlStatusTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectComplianceControlStatusTypeSelectorImpl::new,
                GitLabProjectComplianceControlStatusTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", "x", GitLabProjectComplianceControlStatus.PASS, Instant.parse("2024-05-01T10:15:30Z"));
    }
}
