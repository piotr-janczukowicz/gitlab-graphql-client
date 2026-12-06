package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiPipelineCreationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiPipelineCreationRequestSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"error\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"pipeline\":{\"active\": true}" + ","
                    + "\"pipelineId\":\"x\"" + "," + "\"status\":\"FAILED\"" + "," + "\"userInitiated\":true" + "}";

    private static List<Object> readWithArguments(final GitLabCiPipelineCreationRequestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.error());
        values.add(selector.id());
        values.add(selector.pipeline(GitLabPipelineSelector::active));
        values.add(selector.pipelineId());
        values.add(selector.status());
        values.add(selector.userInitiated());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiPipelineCreationRequestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiPipelineCreationRequestSelectorImpl::new,
                GitLabCiPipelineCreationRequestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true, "x", GitLabCiPipelineCreationStatus.FAILED, true);
    }
}
