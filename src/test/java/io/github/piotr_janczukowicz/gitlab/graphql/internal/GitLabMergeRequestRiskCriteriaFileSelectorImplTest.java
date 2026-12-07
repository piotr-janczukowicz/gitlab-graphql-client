package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestRiskCriteriaLayer;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestRiskCriteriaFileSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"commitSha\":\"x\"" + "," + "\"layer\":\"INSTANCE\"" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMergeRequestRiskCriteriaFileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.commitSha());
        values.add(selector.layer());
        values.add(selector.webPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestRiskCriteriaFileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestRiskCriteriaFileSelectorImpl::new,
                GitLabMergeRequestRiskCriteriaFileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabMergeRequestRiskCriteriaLayer.INSTANCE, "x");
    }
}
