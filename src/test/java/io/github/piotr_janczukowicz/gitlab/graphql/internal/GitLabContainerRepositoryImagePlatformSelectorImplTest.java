package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRepositoryImagePlatformSelectorImplTest {

    private static final String RESPONSE = "{" + "\"architecture\":\"x\"" + "," + "\"os\":\"x\"" + ","
            + "\"osVersion\":\"x\"" + "," + "\"variant\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRepositoryImagePlatformSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.architecture());
        values.add(selector.os());
        values.add(selector.osVersion());
        values.add(selector.variant());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRepositoryImagePlatformSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositoryImagePlatformSelectorImpl::new,
                GitLabContainerRepositoryImagePlatformSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
