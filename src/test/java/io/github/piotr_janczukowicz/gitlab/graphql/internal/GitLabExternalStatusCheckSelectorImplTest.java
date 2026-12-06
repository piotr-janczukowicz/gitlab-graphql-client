package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabExternalStatusCheckSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"externalUrl\":\"x\"" + "," + "\"hmac\":true" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabExternalStatusCheckSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.externalUrl());
        values.add(selector.hmac());
        values.add(selector.id());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabExternalStatusCheckSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabExternalStatusCheckSelectorImpl::new,
                GitLabExternalStatusCheckSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", "x");
    }
}
