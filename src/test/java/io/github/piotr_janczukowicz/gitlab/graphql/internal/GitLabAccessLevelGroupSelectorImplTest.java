package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAccessLevelGroupSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"parent\":{\"avatarUrl\": \"x\"}" + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAccessLevelGroupSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.parent(GitLabAccessLevelGroupSelector::avatarUrl));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAccessLevelGroupSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAccessLevelGroupSelectorImpl::new,
                GitLabAccessLevelGroupSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x");
    }
}
