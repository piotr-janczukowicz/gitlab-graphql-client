package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskAreaResultStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaLayer;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestRiskAreaResultSelectorImplTest {

    private static final String RESPONSE = "{" + "\"assessedRiskLevel\":\"LOW\"" + "," + "\"filesCount\":1" + ","
            + "\"layer\":\"INSTANCE\"" + "," + "\"minimumLevel\":\"LOW\"" + "," + "\"name\":\"x\"" + ","
            + "\"reason\":\"x\"" + "," + "\"riskLevel\":\"LOW\"" + "," + "\"status\":\"ASSESSED\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestRiskAreaResultSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.assessedRiskLevel());
        values.add(selector.filesCount());
        values.add(selector.layer());
        values.add(selector.minimumLevel());
        values.add(selector.name());
        values.add(selector.reason());
        values.add(selector.riskLevel());
        values.add(selector.status());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestRiskAreaResultSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestRiskAreaResultSelectorImpl::new,
                GitLabMergeRequestRiskAreaResultSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabMergeRequestRiskLevel.LOW,
                        1,
                        GitLabMergeRequestRiskCriteriaLayer.INSTANCE,
                        GitLabMergeRequestRiskLevel.LOW,
                        "x",
                        "x",
                        GitLabMergeRequestRiskLevel.LOW,
                        GitLabMergeRequestRiskAreaResultStatus.ASSESSED);
    }
}
