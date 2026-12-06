package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigGroupV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigStageV2SelectorImplTest {

    private static final String RESPONSE = "{" + "\"groups\":[{\"name\": \"x\"}]" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigStageV2SelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.groups(GitLabCiConfigGroupV2Selector::name));
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigStageV2SelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiConfigStageV2SelectorImpl::new,
                GitLabCiConfigStageV2SelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x");
    }
}
