package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectFeatureAccessLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureAccessSelectorImplTest {

    private static final String RESPONSE = "{" + "\"integerValue\":1" + "," + "\"stringValue\":\"DISABLED\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectFeatureAccessSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.integerValue());
        values.add(selector.stringValue());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectFeatureAccessSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectFeatureAccessSelectorImpl::new,
                GitLabProjectFeatureAccessSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, GitLabProjectFeatureAccessLevel.DISABLED);
    }
}
