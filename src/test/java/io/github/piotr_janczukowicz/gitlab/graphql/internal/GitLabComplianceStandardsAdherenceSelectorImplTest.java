package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceCheckName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStandard;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComplianceStandardsAdherenceSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"checkName\":\"PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR\"" + "," + "\"id\":\"x\"" + ","
                    + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"standard\":\"GITLAB\"" + ","
                    + "\"status\":\"SUCCESS\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabComplianceStandardsAdherenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.checkName());
        values.add(selector.id());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.standard());
        values.add(selector.status());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComplianceStandardsAdherenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComplianceStandardsAdherenceSelectorImpl::new,
                GitLabComplianceStandardsAdherenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabComplianceStandardsAdherenceCheckName.PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR,
                        "x",
                        1.5,
                        GitLabComplianceStandardsAdherenceStandard.GITLAB,
                        GitLabComplianceStandardsAdherenceStatus.SUCCESS,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
