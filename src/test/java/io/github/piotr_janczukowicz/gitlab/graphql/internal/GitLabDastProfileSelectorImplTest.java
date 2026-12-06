package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastPreScanVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileBranchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileScheduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScannerProfileSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastSiteProfileSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastProfileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"branch\":{\"exists\": true}" + ","
            + "\"dastPreScanVerification\":{\"status\": \"RUNNING\"}" + ","
            + "\"dastProfileSchedule\":{\"active\": true}" + "," + "\"dastScannerProfile\":{\"editPath\": \"x\"}" + ","
            + "\"dastSiteProfile\":{\"editPath\": \"x\"}" + "," + "\"description\":\"x\"" + "," + "\"editPath\":\"x\""
            + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"tagList\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabDastProfileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branch(GitLabDastProfileBranchSelector::exists));
        values.add(selector.dastPreScanVerification(GitLabDastPreScanVerificationSelector::status));
        values.add(selector.dastProfileSchedule(GitLabDastProfileScheduleSelector::active));
        values.add(selector.dastScannerProfile(GitLabDastScannerProfileSelector::editPath));
        values.add(selector.dastSiteProfile(GitLabDastSiteProfileSelector::editPath));
        values.add(selector.description());
        values.add(selector.editPath());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.tagList());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastProfileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabDastProfileSelectorImpl::new, GitLabDastProfileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitLabDastPreScanVerificationStatus.RUNNING,
                        true,
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        List.of("x"));
    }
}
