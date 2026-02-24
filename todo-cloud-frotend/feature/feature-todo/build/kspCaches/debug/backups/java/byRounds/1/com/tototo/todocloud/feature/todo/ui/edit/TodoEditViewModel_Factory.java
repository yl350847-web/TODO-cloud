package com.tototo.todocloud.feature.todo.ui.edit;

import com.tototo.todocloud.core.data.repository.AuthRepository;
import com.tototo.todocloud.core.data.repository.TodoRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class TodoEditViewModel_Factory implements Factory<TodoEditViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<TodoRepository> todoRepositoryProvider;

  public TodoEditViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<TodoRepository> todoRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.todoRepositoryProvider = todoRepositoryProvider;
  }

  @Override
  public TodoEditViewModel get() {
    return newInstance(authRepositoryProvider.get(), todoRepositoryProvider.get());
  }

  public static TodoEditViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<TodoRepository> todoRepositoryProvider) {
    return new TodoEditViewModel_Factory(authRepositoryProvider, todoRepositoryProvider);
  }

  public static TodoEditViewModel newInstance(AuthRepository authRepository,
      TodoRepository todoRepository) {
    return new TodoEditViewModel(authRepository, todoRepository);
  }
}
