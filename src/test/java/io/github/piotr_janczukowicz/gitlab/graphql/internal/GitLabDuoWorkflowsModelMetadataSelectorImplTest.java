package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelHosting;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowsModelMetadataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"hosting\":\"GITLAB\"" + "," + "\"id\":\"x\"" + ","
            + "\"isDefault\":true" + "," + "\"name\":\"x\"" + "," + "\"provider\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDuoWorkflowsModelMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.hosting());
        values.add(selector.id());
        values.add(selector.isDefault());
        values.add(selector.name());
        values.add(selector.provider());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowsModelMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowsModelMetadataSelectorImpl::new,
                GitLabDuoWorkflowsModelMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabDuoWorkflowsModelHosting.GITLAB, "x", true, "x", "x");
    }
}
